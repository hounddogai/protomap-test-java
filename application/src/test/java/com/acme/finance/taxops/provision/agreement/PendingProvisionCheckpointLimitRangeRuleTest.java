package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingProvisionCheckpointLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        PendingProvisionCheckpointLimitRangeRule rule = new PendingProvisionCheckpointLimitRangeRule(16, 120);
        PendingProvisionCheckpoint item = PendingProvisionCheckpoints.newPendingProvisionCheckpoint("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
