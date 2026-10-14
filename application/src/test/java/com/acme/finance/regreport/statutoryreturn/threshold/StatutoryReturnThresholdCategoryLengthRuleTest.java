package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnThresholdCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        StatutoryReturnThresholdCategoryLengthRule rule = new StatutoryReturnThresholdCategoryLengthRule(120);
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("x", "y");
        item.setCategory("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
