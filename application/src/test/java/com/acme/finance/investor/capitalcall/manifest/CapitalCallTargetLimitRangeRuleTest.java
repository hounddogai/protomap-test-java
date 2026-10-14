package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallTargetLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        CapitalCallTargetLimitRangeRule rule = new CapitalCallTargetLimitRangeRule(16, 80);
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
