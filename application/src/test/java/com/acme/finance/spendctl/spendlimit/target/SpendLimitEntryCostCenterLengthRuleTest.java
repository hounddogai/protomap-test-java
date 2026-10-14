package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitEntryCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        SpendLimitEntryCostCenterLengthRule rule = new SpendLimitEntryCostCenterLengthRule(255);
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("x", "y");
        item.setCostCenter("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
