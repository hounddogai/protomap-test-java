package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAmortizationAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveAmortizationAdjustmentRequiredCodeRule rule = new AdaptiveAmortizationAdjustmentRequiredCodeRule("adaptive amortization adjustment needs a value");
        AdaptiveAmortizationAdjustment item = AdaptiveAmortizationAdjustments.newAdaptiveAmortizationAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
