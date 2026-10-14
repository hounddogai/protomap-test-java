package com.acme.finance.credit.exposure.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveExposureEntryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveExposureEntryRequiredTitleRule rule = new AdaptiveExposureEntryRequiredTitleRule("adaptive exposure entry needs an entry");
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
