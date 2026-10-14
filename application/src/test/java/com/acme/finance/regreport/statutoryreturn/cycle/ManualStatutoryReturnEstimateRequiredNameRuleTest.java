package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnEstimateRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualStatutoryReturnEstimateRequiredNameRule rule = new ManualStatutoryReturnEstimateRequiredNameRule("manual statutory return estimate needs this field");
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
