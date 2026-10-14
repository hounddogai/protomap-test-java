package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public final class CollateralDigestRules {
    private CollateralDigestRules() {}

    public static CollateralDigestValidator defaultCollateralDigestValidator() {
        return new CollateralDigestValidator(
                new ArrayList<>(List.of(
                        new CollateralDigestTitleLengthRule(32),
                        new CollateralDigestRequiredTitleRule("collateral digest needs this field"),
                        new CollateralDigestCodePrefixRule("X"),
                        new CollateralDigestAttemptsRangeRule(120, 120))));
    }
}
