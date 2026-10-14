package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementMilestoneUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        BankStatementMilestoneUpdatedAtRangeRule rule = new BankStatementMilestoneUpdatedAtRangeRule(1000, 3600);
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
