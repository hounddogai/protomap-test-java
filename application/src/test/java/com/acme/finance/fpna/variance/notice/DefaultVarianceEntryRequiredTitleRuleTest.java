package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultVarianceEntryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultVarianceEntryRequiredTitleRule rule = new DefaultVarianceEntryRequiredTitleRule("default variance entry needs this field");
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
