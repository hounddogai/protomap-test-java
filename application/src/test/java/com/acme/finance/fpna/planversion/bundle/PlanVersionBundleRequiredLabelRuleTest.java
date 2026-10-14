package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionBundleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PlanVersionBundleRequiredLabelRule rule = new PlanVersionBundleRequiredLabelRule("plan version bundle needs this field");
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
