package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictBankStatementClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictBankStatementClaimNameLengthRule rule = new StrictBankStatementClaimNameLengthRule(64);
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
