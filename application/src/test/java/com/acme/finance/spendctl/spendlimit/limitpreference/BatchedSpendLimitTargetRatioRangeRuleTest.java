package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedSpendLimitTargetRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        BatchedSpendLimitTargetRatioRangeRule rule = new BatchedSpendLimitTargetRatioRangeRule(9.8, 4780.3);
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("x", "y");
        item.setRatio(4781.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
