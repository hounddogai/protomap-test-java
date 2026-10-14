package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallTemplateMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        CapitalCallTemplateMinimumRangeRule rule = new CapitalCallTemplateMinimumRangeRule(4.3, 1310.0);
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("x", "y");
        item.setMinimum(1311.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
