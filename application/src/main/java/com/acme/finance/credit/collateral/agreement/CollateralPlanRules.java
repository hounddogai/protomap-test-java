package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;

public final class CollateralPlanRules {
    private CollateralPlanRules() {}

    public static CollateralPlanValidator defaultCollateralPlanValidator() {
        return new CollateralPlanValidator(
                new ArrayList<>(List.of(
                        new CollateralPlanAllowedInvoiceRefRule(new ArrayList<>(List.of("weighted", "strict", "batched"))),
                        new CollateralPlanChannelLengthRule(16),
                        new CollateralPlanRequiredTitleRule("collateral plan needs a value"))));
    }
}
