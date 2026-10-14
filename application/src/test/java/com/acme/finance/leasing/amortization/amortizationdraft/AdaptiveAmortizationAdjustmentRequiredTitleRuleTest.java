package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAmortizationAdjustmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveAmortizationAdjustmentRequiredTitleRule rule = new AdaptiveAmortizationAdjustmentRequiredTitleRule("adaptive amortization adjustment needs a value");
        AdaptiveAmortizationAdjustment item = AdaptiveAmortizationAdjustments.newAdaptiveAmortizationAdjustment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
