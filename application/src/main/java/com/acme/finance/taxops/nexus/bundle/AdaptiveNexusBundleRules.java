package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveNexusBundleRules {
    private AdaptiveNexusBundleRules() {}

    public static AdaptiveNexusBundleValidator defaultAdaptiveNexusBundleValidator() {
        return new AdaptiveNexusBundleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveNexusBundleVersionRangeRule(80, 86400),
                        new AdaptiveNexusBundleRequiredChecksumRule("adaptive nexus bundle needs this field"),
                        new AdaptiveNexusBundleLabelLengthRule(64),
                        new AdaptiveNexusBundleRequiredCodeRule("adaptive nexus bundle needs a value"),
                        new AdaptiveNexusBundleChecksumLengthRule(16),
                        new AdaptiveNexusBundleExternalRefLengthRule(16))));
    }
}
