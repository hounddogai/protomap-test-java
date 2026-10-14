package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SpendLimitRecordRequiredCodeRule rule = new SpendLimitRecordRequiredCodeRule("spend limit record needs an entry");
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
