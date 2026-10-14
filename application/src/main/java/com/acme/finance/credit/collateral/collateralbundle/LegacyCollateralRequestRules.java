package com.acme.finance.credit.collateral.collateralbundle;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCollateralRequestRules {
    private LegacyCollateralRequestRules() {}

    public static LegacyCollateralRequestValidator defaultLegacyCollateralRequestValidator() {
        return new LegacyCollateralRequestValidator(
                new ArrayList<>(List.of(
                        new LegacyCollateralRequestRequiredNameRule("legacy collateral request needs a value"),
                        new LegacyCollateralRequestCodePrefixRule("ACM"),
                        new LegacyCollateralRequestVersionRangeRule(32, 86400),
                        new LegacyCollateralRequestNameLengthRule(16),
                        new LegacyCollateralRequestCodeLengthRule(80),
                        new LegacyCollateralRequestAllowedChecksumRule(new ArrayList<>(List.of("lenient"))))));
    }
}
