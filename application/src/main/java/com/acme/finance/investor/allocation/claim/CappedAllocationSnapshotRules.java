package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public final class CappedAllocationSnapshotRules {
    private CappedAllocationSnapshotRules() {}

    public static CappedAllocationSnapshotValidator defaultCappedAllocationSnapshotValidator() {
        return new CappedAllocationSnapshotValidator(
                new ArrayList<>(List.of(
                        new CappedAllocationSnapshotTitleLengthRule(255),
                        new CappedAllocationSnapshotRequiredTitleRule("capped allocation snapshot needs an entry"),
                        new CappedAllocationSnapshotRequiredCodeRule("capped allocation snapshot needs an entry"),
                        new CappedAllocationSnapshotCodePrefixRule("OPS"),
                        new CappedAllocationSnapshotCurrencyLengthRule(120))));
    }
}
