package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementClaimSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        BankStatementClaimSegmentLengthRule rule = new BankStatementClaimSegmentLengthRule(255);
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
