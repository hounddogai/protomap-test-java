package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxReturnRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingTaxReturnRecordRequiredCodeRule rule = new PendingTaxReturnRecordRequiredCodeRule("pending tax return record needs an entry");
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
