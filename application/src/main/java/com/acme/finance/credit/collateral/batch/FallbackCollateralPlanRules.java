package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCollateralPlanRules {
    private FallbackCollateralPlanRules() {}

    public static FallbackCollateralPlanValidator defaultFallbackCollateralPlanValidator() {
        return new FallbackCollateralPlanValidator(
                new ArrayList<>(List.of(
                        new FallbackCollateralPlanTimezoneLengthRule(255),
                        new FallbackCollateralPlanRequiredTimezoneRule("fallback collateral plan needs a value"),
                        new FallbackCollateralPlanInvoiceRefLengthRule(86400),
                        new FallbackCollateralPlanDurationMinutesRangeRule(64, 120))));
    }
}
