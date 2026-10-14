package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementReviewRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        BankStatementReviewRequiredContactEmailRule rule = new BankStatementReviewRequiredContactEmailRule("bank statement review needs a value");
        BankStatementReview item = BankStatementReviews.newBankStatementReview("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
