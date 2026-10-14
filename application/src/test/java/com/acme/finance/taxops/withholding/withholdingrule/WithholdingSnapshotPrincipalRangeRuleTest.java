package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingSnapshotPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        WithholdingSnapshotPrincipalRangeRule rule = new WithholdingSnapshotPrincipalRangeRule(8.0, 3114.7);
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("x", "y");
        item.setPrincipal(3116.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
