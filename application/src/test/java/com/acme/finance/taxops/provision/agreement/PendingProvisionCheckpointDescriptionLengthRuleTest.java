package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingProvisionCheckpointDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        PendingProvisionCheckpointDescriptionLengthRule rule = new PendingProvisionCheckpointDescriptionLengthRule(3600);
        PendingProvisionCheckpoint item = PendingProvisionCheckpoints.newPendingProvisionCheckpoint("x", "y");
        item.setDescription("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
