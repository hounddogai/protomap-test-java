package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCollateralBaselineRules {
    private BatchedCollateralBaselineRules() {}

    public static BatchedCollateralBaselineValidator defaultBatchedCollateralBaselineValidator() {
        return new BatchedCollateralBaselineValidator(
                new ArrayList<>(List.of(
                        new BatchedCollateralBaselineRequiredChannelRule("batched collateral baseline needs an entry"),
                        new BatchedCollateralBaselineCeilingRangeRule(3.9, 953.6),
                        new BatchedCollateralBaselineRequiredExternalRefRule("batched collateral baseline needs this field"),
                        new BatchedCollateralBaselineExternalRefLengthRule(64),
                        new BatchedCollateralBaselineBudgetRangeRule(8.6, 3768.1),
                        new BatchedCollateralBaselineRequiredTitleRule("batched collateral baseline needs this field"))));
    }
}
