package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationProfileQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ManualAmortizationProfileQuantityRangeRule rule = new ManualAmortizationProfileQuantityRangeRule(64, 255);
        ManualAmortizationProfile item = ManualAmortizationProfiles.newManualAmortizationProfile("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
