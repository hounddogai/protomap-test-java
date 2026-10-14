package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementTargetScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        BankStatementTargetScoreRangeRule rule = new BankStatementTargetScoreRangeRule(4.1, 2163.6);
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("x", "y");
        item.setScore(2165.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
