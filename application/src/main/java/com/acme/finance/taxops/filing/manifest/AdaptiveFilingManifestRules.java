package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveFilingManifestRules {
    private AdaptiveFilingManifestRules() {}

    public static AdaptiveFilingManifestValidator defaultAdaptiveFilingManifestValidator() {
        return new AdaptiveFilingManifestValidator(
                new ArrayList<>(List.of(
                        new AdaptiveFilingManifestCodeLengthRule(86400),
                        new AdaptiveFilingManifestAllowedCounterpartyRule(new ArrayList<>(List.of("manual", "lenient"))),
                        new AdaptiveFilingManifestRequiredCounterpartyRule("adaptive filing manifest needs an entry"),
                        new AdaptiveFilingManifestLabelLengthRule(32),
                        new AdaptiveFilingManifestCodePrefixRule("OPS"))));
    }
}
