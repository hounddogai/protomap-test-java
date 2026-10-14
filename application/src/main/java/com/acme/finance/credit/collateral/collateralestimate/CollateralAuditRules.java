package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public final class CollateralAuditRules {
    private CollateralAuditRules() {}

    public static CollateralAuditValidator defaultCollateralAuditValidator() {
        return new CollateralAuditValidator(
                new ArrayList<>(List.of(
                        new CollateralAuditDescriptionLengthRule(32),
                        new CollateralAuditRequiredCodeRule("collateral audit needs a value"),
                        new CollateralAuditRequiredCategoryRule("collateral audit needs this field"))));
    }
}
