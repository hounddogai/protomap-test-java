package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDeferralCheckpointApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PendingDeferralCheckpointApprovalLimitRangeRule rule = new PendingDeferralCheckpointApprovalLimitRangeRule(1.8, 1315.6);
        PendingDeferralCheckpoint item = PendingDeferralCheckpoints.newPendingDeferralCheckpoint("x", "y");
        item.setApprovalLimit(1317.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
