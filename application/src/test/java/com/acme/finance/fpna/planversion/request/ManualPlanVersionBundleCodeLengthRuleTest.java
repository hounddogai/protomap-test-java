package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualPlanVersionBundleCodeLengthRule rule = new ManualPlanVersionBundleCodeLengthRule(1000);
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
