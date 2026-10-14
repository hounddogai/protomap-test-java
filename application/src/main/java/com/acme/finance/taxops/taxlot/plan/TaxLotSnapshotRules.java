package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotSnapshotRules {
    private TaxLotSnapshotRules() {}

    public static TaxLotSnapshotValidator defaultTaxLotSnapshotValidator() {
        return new TaxLotSnapshotValidator(
                new ArrayList<>(List.of(
                        new TaxLotSnapshotCodePrefixRule("Q"),
                        new TaxLotSnapshotCodeLengthRule(32),
                        new TaxLotSnapshotRequiredNameRule("tax lot snapshot needs an entry"),
                        new TaxLotSnapshotRatioRangeRule(3.0, 1338.0))));
    }
}
