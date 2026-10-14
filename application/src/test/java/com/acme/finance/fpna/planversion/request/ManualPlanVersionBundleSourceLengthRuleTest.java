package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionBundleSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        ManualPlanVersionBundleSourceLengthRule rule = new ManualPlanVersionBundleSourceLengthRule(255);
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("x", "y");
        item.setSource("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
