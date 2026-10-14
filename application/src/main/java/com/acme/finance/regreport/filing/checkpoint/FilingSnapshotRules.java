package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class FilingSnapshotRules {
    private FilingSnapshotRules() {}

    public static FilingSnapshotValidator defaultFilingSnapshotValidator() {
        return new FilingSnapshotValidator(
                new ArrayList<>(List.of(
                        new FilingSnapshotRequiredLabelRule("filing snapshot needs this field"),
                        new FilingSnapshotLabelLengthRule(86400),
                        new FilingSnapshotCodeLengthRule(1000),
                        new FilingSnapshotAllowedPhoneRule(new ArrayList<>()))));
    }
}
