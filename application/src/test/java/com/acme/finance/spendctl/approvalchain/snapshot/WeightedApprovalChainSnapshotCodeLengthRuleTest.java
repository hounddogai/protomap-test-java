package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedApprovalChainSnapshotCodeLengthRule rule = new WeightedApprovalChainSnapshotCodeLengthRule(3600);
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
