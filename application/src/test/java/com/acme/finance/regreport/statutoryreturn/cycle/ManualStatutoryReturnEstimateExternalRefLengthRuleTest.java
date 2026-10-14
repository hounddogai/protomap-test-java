package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnEstimateExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ManualStatutoryReturnEstimateExternalRefLengthRule rule = new ManualStatutoryReturnEstimateExternalRefLengthRule(3600);
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("x", "y");
        item.setExternalRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
