package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnThresholdDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        StrictStatutoryReturnThresholdDescriptionLengthRule rule = new StrictStatutoryReturnThresholdDescriptionLengthRule(64);
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
