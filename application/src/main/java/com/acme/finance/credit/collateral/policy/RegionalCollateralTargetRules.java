package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public final class RegionalCollateralTargetRules {
    private RegionalCollateralTargetRules() {}

    public static RegionalCollateralTargetValidator defaultRegionalCollateralTargetValidator() {
        return new RegionalCollateralTargetValidator(
                new ArrayList<>(List.of(
                        new RegionalCollateralTargetQuantityRangeRule(16, 16),
                        new RegionalCollateralTargetNameLengthRule(80),
                        new RegionalCollateralTargetRequiredNameRule("regional collateral target needs an entry"),
                        new RegionalCollateralTargetSourceLengthRule(255),
                        new RegionalCollateralTargetRequiredCodeRule("regional collateral target needs a value"))));
    }
}
