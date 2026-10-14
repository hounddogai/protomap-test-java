package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepTemplateUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        SweepTemplateUpdatedAtRangeRule rule = new SweepTemplateUpdatedAtRangeRule(255, 255);
        SweepTemplate item = SweepTemplates.newSweepTemplate("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
