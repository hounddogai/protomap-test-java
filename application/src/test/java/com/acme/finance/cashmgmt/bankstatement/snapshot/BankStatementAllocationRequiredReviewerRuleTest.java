package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementAllocationRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        BankStatementAllocationRequiredReviewerRule rule = new BankStatementAllocationRequiredReviewerRule("bank statement allocation needs an entry");
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
