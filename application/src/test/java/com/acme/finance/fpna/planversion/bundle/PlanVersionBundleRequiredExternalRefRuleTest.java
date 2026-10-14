package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionBundleRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        PlanVersionBundleRequiredExternalRefRule rule = new PlanVersionBundleRequiredExternalRefRule("plan version bundle needs this field");
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
