package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalWithholdingSnapshotRules {
    private SeasonalWithholdingSnapshotRules() {}

    public static SeasonalWithholdingSnapshotValidator defaultSeasonalWithholdingSnapshotValidator() {
        return new SeasonalWithholdingSnapshotValidator(
                new ArrayList<>(List.of(
                        new SeasonalWithholdingSnapshotRequiredTitleRule("seasonal withholding snapshot needs an entry"),
                        new SeasonalWithholdingSnapshotCodePrefixRule("ACM"),
                        new SeasonalWithholdingSnapshotInterestRateRangeRule(9.5, 168.9))));
    }
}
