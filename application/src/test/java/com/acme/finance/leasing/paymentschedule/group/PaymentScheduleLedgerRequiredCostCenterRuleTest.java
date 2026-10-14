package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleLedgerRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        PaymentScheduleLedgerRequiredCostCenterRule rule = new PaymentScheduleLedgerRequiredCostCenterRule("payment schedule ledger needs this field");
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
