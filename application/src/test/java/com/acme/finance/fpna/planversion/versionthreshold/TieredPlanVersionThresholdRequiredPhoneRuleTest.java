package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionThresholdRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        TieredPlanVersionThresholdRequiredPhoneRule rule = new TieredPlanVersionThresholdRequiredPhoneRule("tiered plan version threshold needs an entry");
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
