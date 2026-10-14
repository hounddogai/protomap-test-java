package com.acme.finance.leasing.renewal.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRenewalCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingRenewalCheckpointRequiredNameRule rule = new PendingRenewalCheckpointRequiredNameRule("pending renewal checkpoint needs an entry");
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
