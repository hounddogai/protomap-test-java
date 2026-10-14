package com.acme.finance.credit.collateral.cycle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCollateralCycleRules {
    private SeasonalCollateralCycleRules() {}

    public static SeasonalCollateralCycleValidator defaultSeasonalCollateralCycleValidator() {
        return new SeasonalCollateralCycleValidator(
                new ArrayList<>(List.of(
                        new SeasonalCollateralCycleRequiredCodeRule("seasonal collateral cycle needs this field"),
                        new SeasonalCollateralCycleRequiredLabelRule("seasonal collateral cycle needs an entry"),
                        new SeasonalCollateralCycleLabelLengthRule(3600))));
    }
}
