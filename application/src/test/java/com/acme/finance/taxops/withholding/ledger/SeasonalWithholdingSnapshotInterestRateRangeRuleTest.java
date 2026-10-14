package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingSnapshotInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        SeasonalWithholdingSnapshotInterestRateRangeRule rule = new SeasonalWithholdingSnapshotInterestRateRangeRule(1.9, 65.0);
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("x", "y");
        item.setInterestRate(66.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
