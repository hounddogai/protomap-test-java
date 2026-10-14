package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationThresholdContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        ConsolidationThresholdContactEmailLengthRule rule = new ConsolidationThresholdContactEmailLengthRule(16);
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("x", "y");
        item.setContactEmail("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
