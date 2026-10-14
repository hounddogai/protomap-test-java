package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public final class RegionalCollateralCycleRules {
    private RegionalCollateralCycleRules() {}

    public static RegionalCollateralCycleValidator defaultRegionalCollateralCycleValidator() {
        return new RegionalCollateralCycleValidator(
                new ArrayList<>(List.of(
                        new RegionalCollateralCycleWeightRangeRule(1.2, 3969.7),
                        new RegionalCollateralCycleCodeLengthRule(3600),
                        new RegionalCollateralCycleMaximumRangeRule(2.0, 4543.7))));
    }
}
