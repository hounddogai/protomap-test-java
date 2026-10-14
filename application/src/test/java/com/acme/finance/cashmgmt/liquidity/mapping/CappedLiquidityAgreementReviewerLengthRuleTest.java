package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        CappedLiquidityAgreementReviewerLengthRule rule = new CappedLiquidityAgreementReviewerLengthRule(1000);
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("x", "y");
        item.setReviewer("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
