package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ExposureGroupRequiredLabelRule rule = new ExposureGroupRequiredLabelRule("exposure group needs an entry");
        ExposureGroup item = ExposureGroups.newExposureGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
