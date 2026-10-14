package com.acme.finance.credit.exposure.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveExposureEntryRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        AdaptiveExposureEntryRequiredTimezoneRule rule = new AdaptiveExposureEntryRequiredTimezoneRule("adaptive exposure entry needs this field");
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
