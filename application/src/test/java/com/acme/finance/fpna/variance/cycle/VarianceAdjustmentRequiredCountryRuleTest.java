package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAdjustmentRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        VarianceAdjustmentRequiredCountryRule rule = new VarianceAdjustmentRequiredCountryRule("variance adjustment needs an entry");
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
