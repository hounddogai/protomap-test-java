package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverOverrideSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        CappedDriverOverrideSummaryLengthRule rule = new CappedDriverOverrideSummaryLengthRule(3600);
        CappedDriverOverride item = CappedDriverOverrides.newCappedDriverOverride("x", "y");
        item.setSummary("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
