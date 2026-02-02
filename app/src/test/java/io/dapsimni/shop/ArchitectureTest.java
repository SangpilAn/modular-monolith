package io.dapsimni.shop;

import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.library.dependencies.SlicesRuleDefinition;
import org.junit.jupiter.api.Test;

public class ArchitectureTest {

    @Test
    void modules_should_not_have_cyclic_dependencies() {
        var classes = new ClassFileImporter().importPackages("io.dapsimni.shop");

        // 순환 금지 테스트
        SlicesRuleDefinition.slices()
                .matching("io.dapsimni.shop.(*)..")
                .should().beFreeOfCycles()
                .check(classes);
    }
}
