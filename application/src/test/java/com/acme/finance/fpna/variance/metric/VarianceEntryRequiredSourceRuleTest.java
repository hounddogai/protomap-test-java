package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceEntryRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        VarianceEntryRequiredSourceRule rule = new VarianceEntryRequiredSourceRule("variance entry needs a value");
        VarianceEntry item = VarianceEntries.newVarianceEntry("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
