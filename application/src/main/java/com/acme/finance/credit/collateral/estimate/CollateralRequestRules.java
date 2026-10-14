package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public final class CollateralRequestRules {
    private CollateralRequestRules() {}

    public static CollateralRequestValidator defaultCollateralRequestValidator() {
        return new CollateralRequestValidator(
                new ArrayList<>(List.of(
                        new CollateralRequestCounterpartyLengthRule(64),
                        new CollateralRequestAllowedCodeRule(new ArrayList<>(List.of("scheduled", "regional", "weighted"))),
                        new CollateralRequestBudgetRangeRule(5.1, 4518.8))));
    }
}
