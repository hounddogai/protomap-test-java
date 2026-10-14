package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class CollateralSnapshotRules {
    private CollateralSnapshotRules() {}

    public static CollateralSnapshotValidator defaultCollateralSnapshotValidator() {
        return new CollateralSnapshotValidator(
                new ArrayList<>(List.of(
                        new CollateralSnapshotApprovedGuardRule(3600),
                        new CollateralSnapshotCodeLengthRule(1000),
                        new CollateralSnapshotRequiredLocaleRule("collateral snapshot needs an entry"),
                        new CollateralSnapshotMarginRangeRule(7.2, 1515.3))));
    }
}
