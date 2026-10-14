package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCollateralClaimRules {
    private AdaptiveCollateralClaimRules() {}

    public static AdaptiveCollateralClaimValidator defaultAdaptiveCollateralClaimValidator() {
        return new AdaptiveCollateralClaimValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCollateralClaimCodePrefixRule("REF"),
                        new AdaptiveCollateralClaimTitleLengthRule(120),
                        new AdaptiveCollateralClaimWindowDaysRangeRule(255, 255),
                        new AdaptiveCollateralClaimRequiredFiscalPeriodRule("adaptive collateral claim needs an entry"),
                        new AdaptiveCollateralClaimAllowedTitleRule(new ArrayList<>(List.of("scheduled", "batched", "manual"))))));
    }
}
