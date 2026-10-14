package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposurePlanRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ExposurePlanRequiredTitleRule rule = new ExposurePlanRequiredTitleRule("exposure plan needs this field");
        ExposurePlan item = ExposurePlans.newExposurePlan("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
