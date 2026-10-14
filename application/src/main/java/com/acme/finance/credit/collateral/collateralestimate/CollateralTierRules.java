package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public final class CollateralTierRules {
    private CollateralTierRules() {}

    public static CollateralTierValidator defaultCollateralTierValidator() {
        return new CollateralTierValidator(
                new ArrayList<>(List.of(
                        new CollateralTierRequiredRegionRule("collateral tier needs this field"),
                        new CollateralTierTitleLengthRule(32),
                        new CollateralTierRequiredCodeRule("collateral tier needs this field"))));
    }
}
