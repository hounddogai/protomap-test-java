package com.acme.finance.leasing.renewal.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRenewalCheckpointRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        PendingRenewalCheckpointRequiredLocaleRule rule = new PendingRenewalCheckpointRequiredLocaleRule("pending renewal checkpoint needs this field");
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
