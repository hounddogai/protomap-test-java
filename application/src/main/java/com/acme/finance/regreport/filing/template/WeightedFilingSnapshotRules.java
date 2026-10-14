package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public final class WeightedFilingSnapshotRules {
    private WeightedFilingSnapshotRules() {}

    public static WeightedFilingSnapshotValidator defaultWeightedFilingSnapshotValidator() {
        return new WeightedFilingSnapshotValidator(
                new ArrayList<>(List.of(
                        new WeightedFilingSnapshotAllowedRegionRule(new ArrayList<>(List.of("seasonal", "default"))),
                        new WeightedFilingSnapshotCodePrefixRule("ACM"),
                        new WeightedFilingSnapshotCostRangeRule(8.6, 2157.8),
                        new WeightedFilingSnapshotRegionLengthRule(3600),
                        new WeightedFilingSnapshotArchivedGuardRule(4.3))));
    }
}
