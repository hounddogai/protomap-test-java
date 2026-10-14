package com.acme.finance.credit.exposure.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveExposureEntrySequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AdaptiveExposureEntrySequenceRangeRule rule = new AdaptiveExposureEntrySequenceRangeRule(64, 1000);
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
