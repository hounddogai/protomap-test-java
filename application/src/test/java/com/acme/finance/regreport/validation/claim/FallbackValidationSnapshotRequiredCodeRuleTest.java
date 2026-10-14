package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackValidationSnapshotRequiredCodeRule rule = new FallbackValidationSnapshotRequiredCodeRule("fallback validation snapshot needs this field");
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
