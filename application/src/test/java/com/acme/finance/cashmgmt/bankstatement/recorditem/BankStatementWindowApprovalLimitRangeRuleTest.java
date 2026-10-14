package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementWindowApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        BankStatementWindowApprovalLimitRangeRule rule = new BankStatementWindowApprovalLimitRangeRule(0.7, 157.5);
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("x", "y");
        item.setApprovalLimit(159.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
