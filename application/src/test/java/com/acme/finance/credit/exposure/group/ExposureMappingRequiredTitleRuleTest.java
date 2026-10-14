package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureMappingRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ExposureMappingRequiredTitleRule rule = new ExposureMappingRequiredTitleRule("exposure mapping needs a value");
        ExposureMapping item = ExposureMappings.newExposureMapping("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
