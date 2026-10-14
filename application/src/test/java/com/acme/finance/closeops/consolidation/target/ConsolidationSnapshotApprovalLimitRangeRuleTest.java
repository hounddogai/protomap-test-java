package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationSnapshotApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        ConsolidationSnapshotApprovalLimitRangeRule rule = new ConsolidationSnapshotApprovalLimitRangeRule(6.0, 110.1);
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("x", "y");
        item.setApprovalLimit(111.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
