package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualRuleLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        AccrualRuleLedgerCodeLengthRule rule = new AccrualRuleLedgerCodeLengthRule(120);
        AccrualRule item = AccrualRules.newAccrualRule("x", "y");
        item.setLedgerCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
