package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public final class CollateralPolicyRules {
    private CollateralPolicyRules() {}

    public static CollateralPolicyValidator defaultCollateralPolicyValidator() {
        return new CollateralPolicyValidator(
                new ArrayList<>(List.of(
                        new CollateralPolicyTitleLengthRule(3600),
                        new CollateralPolicyDurationMinutesRangeRule(32, 120),
                        new CollateralPolicyCodePrefixRule("OPS"),
                        new CollateralPolicyCodeLengthRule(255))));
    }
}
