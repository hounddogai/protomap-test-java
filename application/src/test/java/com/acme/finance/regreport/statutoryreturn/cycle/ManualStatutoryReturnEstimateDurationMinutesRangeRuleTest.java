package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnEstimateDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        ManualStatutoryReturnEstimateDurationMinutesRangeRule rule = new ManualStatutoryReturnEstimateDurationMinutesRangeRule(32, 120);
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
