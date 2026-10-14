package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementEstimateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BankStatementEstimateLabelLengthRule rule = new BankStatementEstimateLabelLengthRule(120);
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
