package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementAllocationRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BankStatementAllocationRequiredNameRule rule = new BankStatementAllocationRequiredNameRule("bank statement allocation needs this field");
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
