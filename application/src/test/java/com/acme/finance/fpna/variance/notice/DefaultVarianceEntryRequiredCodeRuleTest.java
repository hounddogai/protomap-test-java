package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultVarianceEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultVarianceEntryRequiredCodeRule rule = new DefaultVarianceEntryRequiredCodeRule("default variance entry needs a value");
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
