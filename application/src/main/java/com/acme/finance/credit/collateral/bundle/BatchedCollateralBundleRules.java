package com.acme.finance.credit.collateral.bundle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCollateralBundleRules {
    private BatchedCollateralBundleRules() {}

    public static BatchedCollateralBundleValidator defaultBatchedCollateralBundleValidator() {
        return new BatchedCollateralBundleValidator(
                new ArrayList<>(List.of(
                        new BatchedCollateralBundleLabelLengthRule(64),
                        new BatchedCollateralBundleCodeLengthRule(32),
                        new BatchedCollateralBundleRequiredCodeRule("batched collateral bundle needs an entry"),
                        new BatchedCollateralBundleLedgerCodeLengthRule(86400),
                        new BatchedCollateralBundleAllowedLedgerCodeRule(
                                new ArrayList<>(List.of("rolling", "capped", "global"))),
                        new BatchedCollateralBundleScoreRangeRule(4.1, 624.6))));
    }
}
