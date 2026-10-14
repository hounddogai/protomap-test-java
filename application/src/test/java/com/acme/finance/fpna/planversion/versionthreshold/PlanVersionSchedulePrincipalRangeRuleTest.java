package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionSchedulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        PlanVersionSchedulePrincipalRangeRule rule = new PlanVersionSchedulePrincipalRangeRule(8.6, 1916.4);
        PlanVersionSchedule item = PlanVersionSchedules.newPlanVersionSchedule("x", "y");
        item.setPrincipal(1917.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
