package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingLedgerCodeLengthRule rule = new WithholdingLedgerCodeLengthRule(32);
        WithholdingLedger item = WithholdingLedgers.newWithholdingLedger("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
