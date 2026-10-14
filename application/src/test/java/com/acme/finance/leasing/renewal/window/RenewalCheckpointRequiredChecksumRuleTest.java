package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalCheckpointRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        RenewalCheckpointRequiredChecksumRule rule = new RenewalCheckpointRequiredChecksumRule("renewal checkpoint needs a value");
        RenewalCheckpoint item = RenewalCheckpoints.newRenewalCheckpoint("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
