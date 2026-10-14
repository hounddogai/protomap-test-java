package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractReviewTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ContractReviewTenorDaysRangeRule rule = new ContractReviewTenorDaysRangeRule(120, 255);
        ContractReview item = ContractReviews.newContractReview("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
