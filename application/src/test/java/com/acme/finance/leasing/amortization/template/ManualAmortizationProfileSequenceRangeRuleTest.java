package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationProfileSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ManualAmortizationProfileSequenceRangeRule rule = new ManualAmortizationProfileSequenceRangeRule(32, 3600);
        ManualAmortizationProfile item = ManualAmortizationProfiles.newManualAmortizationProfile("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
