package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementRuleBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        BankStatementRuleBatchSizeRangeRule rule = new BankStatementRuleBatchSizeRangeRule(120, 255);
        BankStatementRule item = BankStatementRules.newBankStatementRule("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
