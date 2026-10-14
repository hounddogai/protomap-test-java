package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnTargetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StatutoryReturnTargetTitleLengthRule rule = new StatutoryReturnTargetTitleLengthRule(32);
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
