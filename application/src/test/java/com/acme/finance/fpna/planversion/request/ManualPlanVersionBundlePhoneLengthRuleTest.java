package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionBundlePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ManualPlanVersionBundlePhoneLengthRule rule = new ManualPlanVersionBundlePhoneLengthRule(64);
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("x", "y");
        item.setPhone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
