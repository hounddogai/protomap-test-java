package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineLedgerReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        CreditLineLedgerReviewerLengthRule rule = new CreditLineLedgerReviewerLengthRule(3600);
        CreditLineLedger item = CreditLineLedgers.newCreditLineLedger("x", "y");
        item.setReviewer("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
