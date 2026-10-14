package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BankStatementTierTitleLengthRule rule = new BankStatementTierTitleLengthRule(64);
        BankStatementTier item = BankStatementTiers.newBankStatementTier("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
