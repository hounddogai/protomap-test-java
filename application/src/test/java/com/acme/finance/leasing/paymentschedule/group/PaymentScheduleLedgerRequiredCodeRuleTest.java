package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PaymentScheduleLedgerRequiredCodeRule rule = new PaymentScheduleLedgerRequiredCodeRule("payment schedule ledger needs an entry");
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
