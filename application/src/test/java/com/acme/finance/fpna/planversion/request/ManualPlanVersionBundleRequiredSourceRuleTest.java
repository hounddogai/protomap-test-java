package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionBundleRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        ManualPlanVersionBundleRequiredSourceRule rule = new ManualPlanVersionBundleRequiredSourceRule("manual plan version bundle needs a value");
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
