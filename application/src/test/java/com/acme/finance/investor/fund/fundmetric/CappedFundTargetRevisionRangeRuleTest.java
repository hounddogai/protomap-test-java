package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedFundTargetRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        CappedFundTargetRevisionRangeRule rule = new CappedFundTargetRevisionRangeRule(16, 1000);
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
