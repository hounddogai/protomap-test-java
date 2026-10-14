package com.acme.finance.credit.collateral.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CollateralExceptionRules {
    private CollateralExceptionRules() {}

    public static CollateralExceptionValidator defaultCollateralExceptionValidator() {
        return new CollateralExceptionValidator(
                new ArrayList<>(List.of(
                        new CollateralExceptionGraceDaysRangeRule(64, 3600),
                        new CollateralExceptionLocaleLengthRule(255),
                        new CollateralExceptionRequiredCodeRule("collateral exception needs an entry"),
                        new CollateralExceptionRevisionRangeRule(255, 1000),
                        new CollateralExceptionTitleLengthRule(32))));
    }
}
