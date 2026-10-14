package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedSweepTemplateTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        CappedSweepTemplateTaxRateRangeRule rule = new CappedSweepTemplateTaxRateRangeRule(2.7, 1582.0);
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("x", "y");
        item.setTaxRate(1583.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
