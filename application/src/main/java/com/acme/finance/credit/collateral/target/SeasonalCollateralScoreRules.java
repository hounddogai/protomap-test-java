package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCollateralScoreRules {
    private SeasonalCollateralScoreRules() {}

    public static SeasonalCollateralScoreValidator defaultSeasonalCollateralScoreValidator() {
        return new SeasonalCollateralScoreValidator(
                new ArrayList<>(List.of(
                        new SeasonalCollateralScoreRequiredLedgerCodeRule("seasonal collateral score needs this field"),
                        new SeasonalCollateralScoreCodePrefixRule("Q"),
                        new SeasonalCollateralScoreRequiredEntityCodeRule("seasonal collateral score needs this field"),
                        new SeasonalCollateralScoreLedgerCodeLengthRule(1000),
                        new SeasonalCollateralScoreEntityCodeLengthRule(1000),
                        new SeasonalCollateralScoreRetriesRangeRule(80, 80))));
    }
}
