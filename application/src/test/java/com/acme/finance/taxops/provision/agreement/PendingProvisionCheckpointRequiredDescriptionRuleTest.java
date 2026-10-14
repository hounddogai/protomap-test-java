package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingProvisionCheckpointRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        PendingProvisionCheckpointRequiredDescriptionRule rule = new PendingProvisionCheckpointRequiredDescriptionRule("pending provision checkpoint needs a value");
        PendingProvisionCheckpoint item = PendingProvisionCheckpoints.newPendingProvisionCheckpoint("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
