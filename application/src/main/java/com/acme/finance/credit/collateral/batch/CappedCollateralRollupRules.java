package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public final class CappedCollateralRollupRules {
    private CappedCollateralRollupRules() {}

    public static CappedCollateralRollupValidator defaultCappedCollateralRollupValidator() {
        return new CappedCollateralRollupValidator(
                new ArrayList<>(List.of(
                        new CappedCollateralRollupRetriesRangeRule(16, 32),
                        new CappedCollateralRollupRequiredLabelRule("capped collateral rollup needs a value"),
                        new CappedCollateralRollupAllowedTimezoneRule(new ArrayList<>(List.of("regional", "weighted"))))));
    }
}
