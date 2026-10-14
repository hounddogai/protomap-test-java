package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMetricApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        HeadcountPlanMetricApprovalLimitRangeRule rule = new HeadcountPlanMetricApprovalLimitRangeRule(5.6, 4940.1);
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("x", "y");
        item.setApprovalLimit(4941.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
