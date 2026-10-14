package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredApprovalChainEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredApprovalChainEstimateTitleLengthRule rule = new TieredApprovalChainEstimateTitleLengthRule(255);
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
