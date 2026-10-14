package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnTargetExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        StatutoryReturnTargetExpiresAtRangeRule rule = new StatutoryReturnTargetExpiresAtRangeRule(16, 255);
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("x", "y");
        item.setExpiresAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
