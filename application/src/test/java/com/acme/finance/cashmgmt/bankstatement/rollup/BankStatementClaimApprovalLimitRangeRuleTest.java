package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementClaimApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        BankStatementClaimApprovalLimitRangeRule rule = new BankStatementClaimApprovalLimitRangeRule(4.6, 2166.6);
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("x", "y");
        item.setApprovalLimit(2168.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
