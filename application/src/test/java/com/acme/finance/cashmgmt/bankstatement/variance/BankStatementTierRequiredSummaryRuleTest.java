package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementTierRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        BankStatementTierRequiredSummaryRule rule = new BankStatementTierRequiredSummaryRule("bank statement tier needs this field");
        BankStatementTier item = BankStatementTiers.newBankStatementTier("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
