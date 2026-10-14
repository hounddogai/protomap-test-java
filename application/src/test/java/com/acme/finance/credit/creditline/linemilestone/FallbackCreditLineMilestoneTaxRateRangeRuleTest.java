package com.acme.finance.credit.creditline.linemilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCreditLineMilestoneTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        FallbackCreditLineMilestoneTaxRateRangeRule rule = new FallbackCreditLineMilestoneTaxRateRangeRule(1.2, 1977.1);
        FallbackCreditLineMilestone item = FallbackCreditLineMilestones.newFallbackCreditLineMilestone("x", "y");
        item.setTaxRate(1978.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
