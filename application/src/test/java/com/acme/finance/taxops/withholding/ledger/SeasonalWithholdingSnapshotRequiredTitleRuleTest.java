package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalWithholdingSnapshotRequiredTitleRule rule = new SeasonalWithholdingSnapshotRequiredTitleRule("seasonal withholding snapshot needs this field");
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
