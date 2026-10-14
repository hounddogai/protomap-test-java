package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxReturnRecordTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingTaxReturnRecordTitleLengthRule rule = new PendingTaxReturnRecordTitleLengthRule(86400);
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
