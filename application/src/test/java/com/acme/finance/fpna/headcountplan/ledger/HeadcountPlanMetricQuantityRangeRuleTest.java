package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMetricQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        HeadcountPlanMetricQuantityRangeRule rule = new HeadcountPlanMetricQuantityRangeRule(32, 86400);
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
