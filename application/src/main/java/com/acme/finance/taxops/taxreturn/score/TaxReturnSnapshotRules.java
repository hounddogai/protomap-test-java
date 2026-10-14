package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnSnapshotRules {
    private TaxReturnSnapshotRules() {}

    public static TaxReturnSnapshotValidator defaultTaxReturnSnapshotValidator() {
        return new TaxReturnSnapshotValidator(
                new ArrayList<>(List.of(
                        new TaxReturnSnapshotWindowDaysRangeRule(255, 1000),
                        new TaxReturnSnapshotBatchSizeRangeRule(80, 120),
                        new TaxReturnSnapshotNameLengthRule(16),
                        new TaxReturnSnapshotCodePrefixRule("REF"),
                        new TaxReturnSnapshotRequiredNameRule("tax return snapshot needs an entry"),
                        new TaxReturnSnapshotRequiredLocaleRule("tax return snapshot needs a value"))));
    }
}
