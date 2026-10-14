package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictStatutoryReturnThresholdCodeLengthRule rule = new StrictStatutoryReturnThresholdCodeLengthRule(32);
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
