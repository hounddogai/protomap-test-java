package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavDraftThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        NavDraftThresholdRangeRule rule = new NavDraftThresholdRangeRule(8.3, 3492.4);
        NavDraft item = NavDrafts.newNavDraft("x", "y");
        item.setThreshold(3493.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
