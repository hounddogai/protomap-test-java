package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanQuotaBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        HeadcountPlanQuotaBatchSizeRangeRule rule = new HeadcountPlanQuotaBatchSizeRangeRule(16, 120);
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
