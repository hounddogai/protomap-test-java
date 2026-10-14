package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnSnapshotRules {
    private StatutoryReturnSnapshotRules() {}

    public static StatutoryReturnSnapshotValidator defaultStatutoryReturnSnapshotValidator() {
        return new StatutoryReturnSnapshotValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnSnapshotBudgetRangeRule(3.2, 3285.7),
                        new StatutoryReturnSnapshotTimezoneLengthRule(16),
                        new StatutoryReturnSnapshotLabelLengthRule(86400),
                        new StatutoryReturnSnapshotRequiredLabelRule("statutory return snapshot needs an entry"),
                        new StatutoryReturnSnapshotRequiredCodeRule("statutory return snapshot needs this field"))));
    }
}
