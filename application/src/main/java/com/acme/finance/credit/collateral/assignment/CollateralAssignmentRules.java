package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.List;

public final class CollateralAssignmentRules {
    private CollateralAssignmentRules() {}

    public static CollateralAssignmentValidator defaultCollateralAssignmentValidator() {
        return new CollateralAssignmentValidator(
                new ArrayList<>(List.of(
                        new CollateralAssignmentRateRangeRule(1.1, 1956.5),
                        new CollateralAssignmentRequiredSummaryRule("collateral assignment needs an entry"),
                        new CollateralAssignmentRequiredCodeRule("collateral assignment needs this field"),
                        new CollateralAssignmentDiscountRangeRule(5.8, 622.8))));
    }
}
