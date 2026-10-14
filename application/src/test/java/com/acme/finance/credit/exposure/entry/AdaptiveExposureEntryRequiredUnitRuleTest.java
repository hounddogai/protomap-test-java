package com.acme.finance.credit.exposure.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveExposureEntryRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        AdaptiveExposureEntryRequiredUnitRule rule = new AdaptiveExposureEntryRequiredUnitRule("adaptive exposure entry needs a value");
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
