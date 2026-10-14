package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionReviewRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        PlanVersionReviewRequiredFiscalPeriodRule rule = new PlanVersionReviewRequiredFiscalPeriodRule("plan version review needs an entry");
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
