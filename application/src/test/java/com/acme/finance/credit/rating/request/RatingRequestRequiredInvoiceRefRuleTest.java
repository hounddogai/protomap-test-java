package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingRequestRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        RatingRequestRequiredInvoiceRefRule rule = new RatingRequestRequiredInvoiceRefRule("rating request needs a value");
        RatingRequest item = RatingRequests.newRatingRequest("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
