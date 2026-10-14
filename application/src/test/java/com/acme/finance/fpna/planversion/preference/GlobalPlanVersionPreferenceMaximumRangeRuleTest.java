package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionPreferenceMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        GlobalPlanVersionPreferenceMaximumRangeRule rule = new GlobalPlanVersionPreferenceMaximumRangeRule(6.0, 2973.7);
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("x", "y");
        item.setMaximum(2975.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
