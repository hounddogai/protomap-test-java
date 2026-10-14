package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public final class CollateralTargetRules {
    private CollateralTargetRules() {}

    public static CollateralTargetValidator defaultCollateralTargetValidator() {
        return new CollateralTargetValidator(
                new ArrayList<>(List.of(
                        new CollateralTargetCodePrefixRule("REF"),
                        new CollateralTargetCodeLengthRule(255),
                        new CollateralTargetRequiredTitleRule("collateral target needs a value"))));
    }
}
