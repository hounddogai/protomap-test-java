package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationManifestRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ValidationManifestRequiredCategoryRule rule = new ValidationManifestRequiredCategoryRule("validation manifest needs a value");
        ValidationManifest item = ValidationManifests.newValidationManifest("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
