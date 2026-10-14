package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualHeadcountPlanPreferenceRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ManualHeadcountPlanPreferenceRequiredContactEmailRule rule = new ManualHeadcountPlanPreferenceRequiredContactEmailRule(
                "manual headcount plan preference needs an entry");
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
