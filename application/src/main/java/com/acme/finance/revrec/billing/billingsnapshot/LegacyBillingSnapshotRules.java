package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class LegacyBillingSnapshotRules {
    private LegacyBillingSnapshotRules() {}

    public static LegacyBillingSnapshotValidator defaultLegacyBillingSnapshotValidator() {
        return new LegacyBillingSnapshotValidator(
                new ArrayList<>(List.of(
                        new LegacyBillingSnapshotRequiredTitleRule("legacy billing snapshot needs a value"),
                        new LegacyBillingSnapshotTitleLengthRule(3600),
                        new LegacyBillingSnapshotAllowedSourceRule(new ArrayList<>(List.of("seasonal", "regional", "legacy"))),
                        new LegacyBillingSnapshotRequiredCounterpartyRule("legacy billing snapshot needs a value"),
                        new LegacyBillingSnapshotArchivedGuardRule(1000),
                        new LegacyBillingSnapshotCodeLengthRule(1000))));
    }
}
