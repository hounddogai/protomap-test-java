package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingSnapshotRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        WithholdingSnapshotRequiredReviewerRule rule = new WithholdingSnapshotRequiredReviewerRule("withholding snapshot needs an entry");
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
