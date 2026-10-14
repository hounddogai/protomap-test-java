package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualHeadcountPlanPreferenceUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ManualHeadcountPlanPreferenceUpdatedAtRangeRule rule = new ManualHeadcountPlanPreferenceUpdatedAtRangeRule(32, 120);
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("x", "y");
        item.setUpdatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
