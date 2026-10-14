package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureMappingDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        ExposureMappingDescriptionLengthRule rule = new ExposureMappingDescriptionLengthRule(86400);
        ExposureMapping item = ExposureMappings.newExposureMapping("x", "y");
        item.setDescription("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
