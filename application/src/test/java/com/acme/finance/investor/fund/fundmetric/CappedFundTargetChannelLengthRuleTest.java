package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedFundTargetChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        CappedFundTargetChannelLengthRule rule = new CappedFundTargetChannelLengthRule(16);
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("x", "y");
        item.setChannel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
