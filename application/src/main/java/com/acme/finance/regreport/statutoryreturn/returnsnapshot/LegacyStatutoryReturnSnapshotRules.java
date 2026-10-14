package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class LegacyStatutoryReturnSnapshotRules {
    private LegacyStatutoryReturnSnapshotRules() {}

    public static LegacyStatutoryReturnSnapshotValidator defaultLegacyStatutoryReturnSnapshotValidator() {
        return new LegacyStatutoryReturnSnapshotValidator(
                new ArrayList<>(List.of(
                        new LegacyStatutoryReturnSnapshotAllowedLabelRule(
                                new ArrayList<>(List.of("legacy", "weighted", "pending"))),
                        new LegacyStatutoryReturnSnapshotLocaleLengthRule(255),
                        new LegacyStatutoryReturnSnapshotLabelLengthRule(86400),
                        new LegacyStatutoryReturnSnapshotRequiredLocaleRule("legacy statutory return snapshot needs a value"),
                        new LegacyStatutoryReturnSnapshotRequiredCodeRule("legacy statutory return snapshot needs a value"),
                        new LegacyStatutoryReturnSnapshotCodeLengthRule(120))));
    }
}
