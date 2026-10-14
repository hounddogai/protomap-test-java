package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CollateralScoreRules {
    private CollateralScoreRules() {}

    public static CollateralScoreValidator defaultCollateralScoreValidator() {
        return new CollateralScoreValidator(
                new ArrayList<>(List.of(
                        new CollateralScoreCodePrefixRule("OPS"),
                        new CollateralScoreRequiredCodeRule("collateral score needs a value"),
                        new CollateralScoreLabelLengthRule(64),
                        new CollateralScoreNameLengthRule(16))));
    }
}
