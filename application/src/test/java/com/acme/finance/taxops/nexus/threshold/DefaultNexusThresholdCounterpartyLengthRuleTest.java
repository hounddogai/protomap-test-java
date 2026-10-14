package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNexusThresholdCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        DefaultNexusThresholdCounterpartyLengthRule rule = new DefaultNexusThresholdCounterpartyLengthRule(255);
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("x", "y");
        item.setCounterparty("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
