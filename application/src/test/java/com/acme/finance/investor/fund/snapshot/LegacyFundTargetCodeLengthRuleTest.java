package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFundTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyFundTargetCodeLengthRule rule = new LegacyFundTargetCodeLengthRule(32);
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
