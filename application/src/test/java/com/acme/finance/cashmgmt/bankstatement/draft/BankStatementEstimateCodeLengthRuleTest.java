package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementEstimateCodeLengthRule rule = new BankStatementEstimateCodeLengthRule(80);
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
