package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxReturnRecordRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        PendingTaxReturnRecordRequiredPhoneRule rule = new PendingTaxReturnRecordRequiredPhoneRule("pending tax return record needs a value");
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
