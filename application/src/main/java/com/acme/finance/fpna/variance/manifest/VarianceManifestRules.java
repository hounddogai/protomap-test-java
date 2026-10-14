package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public final class VarianceManifestRules {
    private VarianceManifestRules() {}

    public static VarianceManifestValidator defaultVarianceManifestValidator() {
        return new VarianceManifestValidator(
                new ArrayList<>(List.of(
                        new VarianceManifestRequiredLabelRule("variance manifest needs this field"),
                        new VarianceManifestAllowedCodeRule(new ArrayList<>(List.of("rolling"))),
                        new VarianceManifestRequiredCodeRule("variance manifest needs an entry"),
                        new VarianceManifestRequiredOwnerIdRule("variance manifest needs an entry"),
                        new VarianceManifestCodeLengthRule(1000))));
    }
}
