package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitThresholdRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        SpendLimitThresholdRequiredOwnerIdRule rule = new SpendLimitThresholdRequiredOwnerIdRule("spend limit threshold needs a value");
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
