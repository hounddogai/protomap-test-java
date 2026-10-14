package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepTemplateRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        SweepTemplateRevisionRangeRule rule = new SweepTemplateRevisionRangeRule(16, 86400);
        SweepTemplate item = SweepTemplates.newSweepTemplate("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
