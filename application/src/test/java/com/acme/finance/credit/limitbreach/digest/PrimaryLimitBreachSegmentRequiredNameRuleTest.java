package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryLimitBreachSegmentRequiredNameRule rule = new PrimaryLimitBreachSegmentRequiredNameRule("primary limit breach segment needs a value");
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
