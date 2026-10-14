package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallTargetScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        CapitalCallTargetScoreRangeRule rule = new CapitalCallTargetScoreRangeRule(2.8, 1714.9);
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("x", "y");
        item.setScore(1716.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
