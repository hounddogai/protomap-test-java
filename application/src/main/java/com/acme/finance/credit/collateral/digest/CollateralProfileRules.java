package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public final class CollateralProfileRules {
    private CollateralProfileRules() {}

    public static CollateralProfileValidator defaultCollateralProfileValidator() {
        return new CollateralProfileValidator(
                new ArrayList<>(List.of(
                        new CollateralProfileNameLengthRule(16),
                        new CollateralProfileInterestRateRangeRule(6.2, 4494.9),
                        new CollateralProfileMinimumRangeRule(3.9, 2876.2),
                        new CollateralProfileSourceLengthRule(16))));
    }
}
