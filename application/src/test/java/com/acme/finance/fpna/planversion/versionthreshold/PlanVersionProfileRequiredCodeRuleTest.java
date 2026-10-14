package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PlanVersionProfileRequiredCodeRule rule = new PlanVersionProfileRequiredCodeRule("plan version profile needs an entry");
        PlanVersionProfile item = PlanVersionProfiles.newPlanVersionProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
