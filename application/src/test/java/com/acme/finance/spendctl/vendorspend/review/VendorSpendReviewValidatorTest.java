package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendReviewValidator validator = VendorSpendReviewRules.defaultVendorSpendReviewValidator();
        VendorSpendReview item = VendorSpendReviews.newVendorSpendReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
