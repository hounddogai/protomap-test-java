package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public final class FilingSnapshotRules {
    private FilingSnapshotRules() {}

    public static FilingSnapshotValidator defaultFilingSnapshotValidator() {
        return new FilingSnapshotValidator(
                new ArrayList<>(List.of(
                        new FilingSnapshotAllowedInvoiceRefRule(new ArrayList<>(List.of("strict"))),
                        new FilingSnapshotCeilingRangeRule(1.7, 3965.9),
                        new FilingSnapshotRatioRangeRule(1.2, 3288.9),
                        new FilingSnapshotInvoiceRefLengthRule(64))));
    }
}
