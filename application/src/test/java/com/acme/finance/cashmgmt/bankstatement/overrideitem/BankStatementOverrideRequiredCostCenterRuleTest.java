package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementOverrideRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        BankStatementOverrideRequiredCostCenterRule rule = new BankStatementOverrideRequiredCostCenterRule("bank statement override needs a value");
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
