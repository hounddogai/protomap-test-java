package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallManifestRules {
    private CapitalCallManifestRules() {}

    public static CapitalCallManifestValidator defaultCapitalCallManifestValidator() {
        return new CapitalCallManifestValidator(
                new ArrayList<>(List.of(
                        new CapitalCallManifestNameLengthRule(255),
                        new CapitalCallManifestCodePrefixRule("REF"),
                        new CapitalCallManifestCeilingRangeRule(2.1, 3687.2),
                        new CapitalCallManifestRequiredCodeRule("capital call manifest needs a value"),
                        new CapitalCallManifestRequiredDescriptionRule("capital call manifest needs this field"),
                        new CapitalCallManifestAllowedDescriptionRule(
                                new ArrayList<>(List.of("rolling", "fallback", "batched"))))));
    }
}
