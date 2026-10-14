package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.List;

public final class CollateralMappingRules {
    private CollateralMappingRules() {}

    public static CollateralMappingValidator defaultCollateralMappingValidator() {
        return new CollateralMappingValidator(
                new ArrayList<>(List.of(
                        new CollateralMappingRequiredUnitRule("collateral mapping needs this field"),
                        new CollateralMappingRequiredLabelRule("collateral mapping needs a value"),
                        new CollateralMappingRequiredCodeRule("collateral mapping needs this field"))));
    }
}
