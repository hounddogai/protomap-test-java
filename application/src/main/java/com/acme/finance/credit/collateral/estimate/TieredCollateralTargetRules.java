package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public final class TieredCollateralTargetRules {
    private TieredCollateralTargetRules() {}

    public static TieredCollateralTargetValidator defaultTieredCollateralTargetValidator() {
        return new TieredCollateralTargetValidator(
                new ArrayList<>(List.of(
                        new TieredCollateralTargetLabelLengthRule(120),
                        new TieredCollateralTargetLedgerCodeLengthRule(1000),
                        new TieredCollateralTargetGraceDaysRangeRule(3600, 86400),
                        new TieredCollateralTargetRequiredLabelRule("tiered collateral target needs an entry"),
                        new TieredCollateralTargetRequiredCodeRule("tiered collateral target needs this field"))));
    }
}
