package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBundleBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        FallbackHeadcountPlanBundleBatchSizeRangeRule rule = new FallbackHeadcountPlanBundleBatchSizeRangeRule(64, 3600);
        FallbackHeadcountPlanBundle item = FallbackHeadcountPlanBundles.newFallbackHeadcountPlanBundle("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
