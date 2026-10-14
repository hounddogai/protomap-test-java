package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementAllocationFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        BankStatementAllocationFxRateRangeRule rule = new BankStatementAllocationFxRateRangeRule(1.2, 1550.4);
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("x", "y");
        item.setFxRate(1551.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
