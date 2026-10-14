package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementPolicyRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        BankStatementPolicyRetriesRangeRule rule = new BankStatementPolicyRetriesRangeRule(32, 3600);
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
