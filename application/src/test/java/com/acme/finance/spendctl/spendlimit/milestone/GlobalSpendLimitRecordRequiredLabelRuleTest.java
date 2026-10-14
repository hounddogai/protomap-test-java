package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRecordRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalSpendLimitRecordRequiredLabelRule rule = new GlobalSpendLimitRecordRequiredLabelRule("global spend limit record needs an entry");
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
