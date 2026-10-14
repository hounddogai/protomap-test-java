package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnThresholdEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        StatutoryReturnThresholdEntityCodeLengthRule rule = new StatutoryReturnThresholdEntityCodeLengthRule(120);
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("x", "y");
        item.setEntityCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
