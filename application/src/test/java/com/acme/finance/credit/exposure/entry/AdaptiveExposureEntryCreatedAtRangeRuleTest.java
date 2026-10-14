package com.acme.finance.credit.exposure.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveExposureEntryCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        AdaptiveExposureEntryCreatedAtRangeRule rule = new AdaptiveExposureEntryCreatedAtRangeRule(80, 86400);
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
