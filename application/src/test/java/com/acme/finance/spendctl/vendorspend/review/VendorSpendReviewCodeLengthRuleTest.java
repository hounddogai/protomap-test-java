package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VendorSpendReviewCodeLengthRule rule = new VendorSpendReviewCodeLengthRule(1000);
        VendorSpendReview item = VendorSpendReviews.newVendorSpendReview("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
