package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RenewalCheckpointRequiredLabelRule rule = new RenewalCheckpointRequiredLabelRule("renewal checkpoint needs an entry");
        RenewalCheckpoint item = RenewalCheckpoints.newRenewalCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
