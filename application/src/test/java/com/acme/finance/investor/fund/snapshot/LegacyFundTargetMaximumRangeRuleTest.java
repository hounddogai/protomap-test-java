package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundTargetMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        LegacyFundTargetMaximumRangeRule rule = new LegacyFundTargetMaximumRangeRule(5.4, 3032.2);
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("x", "y");
        item.setMaximum(3033.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
