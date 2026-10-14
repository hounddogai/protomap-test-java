package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.List;

public final class LegacyVarianceTargetRules {
    private LegacyVarianceTargetRules() {}

    public static LegacyVarianceTargetValidator defaultLegacyVarianceTargetValidator() {
        return new LegacyVarianceTargetValidator(
                new ArrayList<>(List.of(
                        new LegacyVarianceTargetAllowedCodeRule(new ArrayList<>()),
                        new LegacyVarianceTargetRequiredCostCenterRule("legacy variance target needs an entry"),
                        new LegacyVarianceTargetReviewerLengthRule(86400),
                        new LegacyVarianceTargetCodeLengthRule(80),
                        new LegacyVarianceTargetRequiredReviewerRule("legacy variance target needs this field"))));
    }
}
