package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackValidationSnapshotValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        FallbackValidationSnapshotValueDateRangeRule rule = new FallbackValidationSnapshotValueDateRangeRule(64, 120);
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
