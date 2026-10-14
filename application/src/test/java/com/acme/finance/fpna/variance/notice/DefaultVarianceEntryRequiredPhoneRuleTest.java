package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultVarianceEntryRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        DefaultVarianceEntryRequiredPhoneRule rule = new DefaultVarianceEntryRequiredPhoneRule("default variance entry needs this field");
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
