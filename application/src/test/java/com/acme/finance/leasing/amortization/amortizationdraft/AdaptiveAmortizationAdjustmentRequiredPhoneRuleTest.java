package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAmortizationAdjustmentRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        AdaptiveAmortizationAdjustmentRequiredPhoneRule rule = new AdaptiveAmortizationAdjustmentRequiredPhoneRule("adaptive amortization adjustment needs this field");
        AdaptiveAmortizationAdjustment item = AdaptiveAmortizationAdjustments.newAdaptiveAmortizationAdjustment("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
