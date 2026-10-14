package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseTemplateCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PeriodCloseTemplateCreatedAtRangeRule rule = new PeriodCloseTemplateCreatedAtRangeRule(80, 1000);
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
