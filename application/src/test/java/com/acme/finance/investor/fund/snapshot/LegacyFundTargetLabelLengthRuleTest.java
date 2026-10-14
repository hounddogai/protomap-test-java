package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFundTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyFundTargetLabelLengthRule rule = new LegacyFundTargetLabelLengthRule(1000);
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
