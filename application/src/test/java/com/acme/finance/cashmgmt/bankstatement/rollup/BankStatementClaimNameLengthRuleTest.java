package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BankStatementClaimNameLengthRule rule = new BankStatementClaimNameLengthRule(3600);
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
