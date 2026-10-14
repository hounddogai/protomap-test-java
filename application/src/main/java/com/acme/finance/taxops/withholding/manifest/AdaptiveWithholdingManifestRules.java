package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveWithholdingManifestRules {
    private AdaptiveWithholdingManifestRules() {}

    public static AdaptiveWithholdingManifestValidator defaultAdaptiveWithholdingManifestValidator() {
        return new AdaptiveWithholdingManifestValidator(
                new ArrayList<>(List.of(
                        new AdaptiveWithholdingManifestTitleLengthRule(80),
                        new AdaptiveWithholdingManifestCodeLengthRule(80),
                        new AdaptiveWithholdingManifestScoreRangeRule(5.0, 2487.8),
                        new AdaptiveWithholdingManifestCountryLengthRule(1000),
                        new AdaptiveWithholdingManifestRequiredCodeRule("adaptive withholding manifest needs an entry"),
                        new AdaptiveWithholdingManifestRateRangeRule(5.0, 65.0))));
    }
}
