package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictBankStatementClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictBankStatementClaimRequiredCodeRule rule = new StrictBankStatementClaimRequiredCodeRule("strict bank statement claim needs this field");
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
