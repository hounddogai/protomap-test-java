package com.acme.finance.investor.allocation.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationSnapshotRules {
    private LegacyAllocationSnapshotRules() {}

    public static LegacyAllocationSnapshotValidator defaultLegacyAllocationSnapshotValidator() {
        return new LegacyAllocationSnapshotValidator(
                new ArrayList<>(List.of(
                        new LegacyAllocationSnapshotAllowedChannelRule(new ArrayList<>(List.of("strict", "adaptive"))),
                        new LegacyAllocationSnapshotTitleLengthRule(32),
                        new LegacyAllocationSnapshotRequiredTitleRule("legacy allocation snapshot needs this field"),
                        new LegacyAllocationSnapshotCodePrefixRule("Q"),
                        new LegacyAllocationSnapshotRequiredCodeRule("legacy allocation snapshot needs a value"),
                        new LegacyAllocationSnapshotRevisionRangeRule(16, 86400))));
    }
}
