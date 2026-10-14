package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class CappedBillingSnapshotRules {
    private CappedBillingSnapshotRules() {}

    public static CappedBillingSnapshotValidator defaultCappedBillingSnapshotValidator() {
        return new CappedBillingSnapshotValidator(
                new ArrayList<>(List.of(
                        new CappedBillingSnapshotRevisionRangeRule(1000, 1000),
                        new CappedBillingSnapshotAllowedTitleRule(new ArrayList<>(List.of("capped", "lenient", "fallback"))),
                        new CappedBillingSnapshotRequiredTitleRule("capped billing snapshot needs an entry"),
                        new CappedBillingSnapshotTitleLengthRule(86400),
                        new CappedBillingSnapshotRequiredCodeRule("capped billing snapshot needs a value"),
                        new CappedBillingSnapshotCodePrefixRule("REF"))));
    }
}
