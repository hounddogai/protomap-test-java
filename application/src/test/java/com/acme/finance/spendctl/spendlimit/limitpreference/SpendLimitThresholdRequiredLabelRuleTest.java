package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SpendLimitThresholdRequiredLabelRule rule = new SpendLimitThresholdRequiredLabelRule("spend limit threshold needs a value");
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
