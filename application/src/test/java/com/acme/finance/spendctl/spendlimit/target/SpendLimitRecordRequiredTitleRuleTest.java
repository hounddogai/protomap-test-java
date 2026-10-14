package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SpendLimitRecordRequiredTitleRule rule = new SpendLimitRecordRequiredTitleRule("spend limit record needs this field");
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
