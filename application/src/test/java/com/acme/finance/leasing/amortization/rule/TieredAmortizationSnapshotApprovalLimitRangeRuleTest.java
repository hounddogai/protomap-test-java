package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationSnapshotApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        TieredAmortizationSnapshotApprovalLimitRangeRule rule = new TieredAmortizationSnapshotApprovalLimitRangeRule(3.7, 870.7);
        TieredAmortizationSnapshot item = TieredAmortizationSnapshots.newTieredAmortizationSnapshot("x", "y");
        item.setApprovalLimit(872.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
