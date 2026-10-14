package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBankStatementClaimStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        StrictBankStatementClaimStartsAtRangeRule rule = new StrictBankStatementClaimStartsAtRangeRule(64, 64);
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("x", "y");
        item.setStartsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
