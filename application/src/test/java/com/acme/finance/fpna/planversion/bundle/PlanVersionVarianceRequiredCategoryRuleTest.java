package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionVarianceRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        PlanVersionVarianceRequiredCategoryRule rule = new PlanVersionVarianceRequiredCategoryRule("plan version variance needs this field");
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
