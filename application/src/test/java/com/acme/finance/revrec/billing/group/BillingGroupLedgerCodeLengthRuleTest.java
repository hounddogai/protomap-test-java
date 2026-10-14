package com.acme.finance.revrec.billing.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingGroupLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        BillingGroupLedgerCodeLengthRule rule = new BillingGroupLedgerCodeLengthRule(32);
        BillingGroup item = BillingGroups.newBillingGroup("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
