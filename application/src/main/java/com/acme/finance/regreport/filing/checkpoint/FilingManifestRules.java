package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class FilingManifestRules {
    private FilingManifestRules() {}

    public static FilingManifestValidator defaultFilingManifestValidator() {
        return new FilingManifestValidator(
                new ArrayList<>(List.of(
                        new FilingManifestRequiredNameRule("filing manifest needs a value"),
                        new FilingManifestCodePrefixRule("Q"),
                        new FilingManifestAllowedCodeRule(new ArrayList<>(List.of("legacy"))))));
    }
}
