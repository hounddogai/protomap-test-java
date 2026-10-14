package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxReturnRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingTaxReturnRecordRequiredTitleRule rule = new PendingTaxReturnRecordRequiredTitleRule("pending tax return record needs an entry");
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
