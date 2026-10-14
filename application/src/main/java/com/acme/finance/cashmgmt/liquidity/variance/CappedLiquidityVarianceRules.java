package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public final class CappedLiquidityVarianceRules {
    private CappedLiquidityVarianceRules() {}

    public static CappedLiquidityVarianceValidator defaultCappedLiquidityVarianceValidator() {
        return new CappedLiquidityVarianceValidator(
                new ArrayList<>(List.of(
                        new CappedLiquidityVarianceCeilingRangeRule(5.7, 2459.8),
                        new CappedLiquidityVarianceCodePrefixRule("Q"),
                        new CappedLiquidityVarianceTenorDaysRangeRule(32, 64),
                        new CappedLiquidityVarianceCodeLengthRule(64),
                        new CappedLiquidityVarianceRequiredCodeRule("capped liquidity variance needs this field"))));
    }
}
