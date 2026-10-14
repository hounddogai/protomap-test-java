package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryLimitBreachSegmentRequiredCodeRule rule = new PrimaryLimitBreachSegmentRequiredCodeRule("primary limit breach segment needs a value");
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
