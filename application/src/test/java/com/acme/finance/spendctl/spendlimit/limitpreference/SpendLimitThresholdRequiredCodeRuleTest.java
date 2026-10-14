package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SpendLimitThresholdRequiredCodeRule rule = new SpendLimitThresholdRequiredCodeRule("spend limit threshold needs a value");
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
