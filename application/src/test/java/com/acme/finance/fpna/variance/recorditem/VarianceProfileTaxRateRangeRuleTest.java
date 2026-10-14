package com.acme.finance.fpna.variance.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceProfileTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        VarianceProfileTaxRateRangeRule rule = new VarianceProfileTaxRateRangeRule(3.3, 2553.3);
        VarianceProfile item = VarianceProfiles.newVarianceProfile("x", "y");
        item.setTaxRate(2554.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
