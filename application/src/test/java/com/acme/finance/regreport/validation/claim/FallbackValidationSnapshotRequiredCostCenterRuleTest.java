package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationSnapshotRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        FallbackValidationSnapshotRequiredCostCenterRule rule = new FallbackValidationSnapshotRequiredCostCenterRule("fallback validation snapshot needs a value");
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
