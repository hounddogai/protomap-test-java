package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionPreferenceRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        GlobalPlanVersionPreferenceRequiredDescriptionRule rule = new GlobalPlanVersionPreferenceRequiredDescriptionRule("global plan version preference needs an entry");
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
