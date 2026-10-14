package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public final class CollateralSlotRules {
    private CollateralSlotRules() {}

    public static CollateralSlotValidator defaultCollateralSlotValidator() {
        return new CollateralSlotValidator(
                new ArrayList<>(List.of(
                        new CollateralSlotLabelLengthRule(16),
                        new CollateralSlotRequiredCategoryRule("collateral slot needs this field"),
                        new CollateralSlotAllowedLabelRule(new ArrayList<>(List.of("rolling"))),
                        new CollateralSlotRegionLengthRule(32),
                        new CollateralSlotCategoryLengthRule(16),
                        new CollateralSlotRequiredCodeRule("collateral slot needs this field"))));
    }
}
