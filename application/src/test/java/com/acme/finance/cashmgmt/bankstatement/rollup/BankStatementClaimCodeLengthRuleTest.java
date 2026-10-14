package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementClaimCodeLengthRule rule = new BankStatementClaimCodeLengthRule(80);
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
