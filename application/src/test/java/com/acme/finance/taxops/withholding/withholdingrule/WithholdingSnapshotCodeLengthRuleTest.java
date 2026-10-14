package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingSnapshotCodeLengthRule rule = new WithholdingSnapshotCodeLengthRule(64);
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
