package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingRequestInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        RatingRequestInvoiceRefLengthRule rule = new RatingRequestInvoiceRefLengthRule(86400);
        RatingRequest item = RatingRequests.newRatingRequest("x", "y");
        item.setInvoiceRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
