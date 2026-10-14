package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ExposureSnapshotRules {
    private ExposureSnapshotRules() {}

    public static ExposureSnapshotValidator defaultExposureSnapshotValidator() {
        return new ExposureSnapshotValidator(
                new ArrayList<>(List.of(
                        new ExposureSnapshotLedgerCodeLengthRule(64),
                        new ExposureSnapshotBudgetRangeRule(6.3, 3652.4),
                        new ExposureSnapshotCodePrefixRule("X"),
                        new ExposureSnapshotRequiredLabelRule("exposure snapshot needs an entry"))));
    }
}
