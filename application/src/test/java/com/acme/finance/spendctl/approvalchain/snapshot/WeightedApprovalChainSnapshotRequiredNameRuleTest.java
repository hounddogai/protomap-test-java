package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WeightedApprovalChainSnapshotRequiredNameRule rule = new WeightedApprovalChainSnapshotRequiredNameRule("weighted approval chain snapshot needs a value");
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
