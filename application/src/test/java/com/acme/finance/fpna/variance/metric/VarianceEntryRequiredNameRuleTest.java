package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceEntryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        VarianceEntryRequiredNameRule rule = new VarianceEntryRequiredNameRule("variance entry needs a value");
        VarianceEntry item = VarianceEntries.newVarianceEntry("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
