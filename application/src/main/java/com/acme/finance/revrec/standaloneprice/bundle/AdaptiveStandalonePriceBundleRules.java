package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveStandalonePriceBundleRules {
    private AdaptiveStandalonePriceBundleRules() {}

    public static AdaptiveStandalonePriceBundleValidator defaultAdaptiveStandalonePriceBundleValidator() {
        return new AdaptiveStandalonePriceBundleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveStandalonePriceBundleRequiredFiscalPeriodRule(
                                "adaptive standalone price bundle needs an entry"),
                        new AdaptiveStandalonePriceBundleRequiredLabelRule("adaptive standalone price bundle needs an entry"),
                        new AdaptiveStandalonePriceBundleAllowedFiscalPeriodRule(new ArrayList<>()),
                        new AdaptiveStandalonePriceBundleTagsLimitRule(
                                255,
                                new ArrayList<>(List.of("batched", "weighted", "scheduled"))),
                        new AdaptiveStandalonePriceBundleCodePrefixRule("ACM"),
                        new AdaptiveStandalonePriceBundleRequiredCurrencyRule("adaptive standalone price bundle needs an entry"))));
    }
}
