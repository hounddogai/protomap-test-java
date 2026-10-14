package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public final class FilingBundleRules {
    private FilingBundleRules() {}

    public static FilingBundleValidator defaultFilingBundleValidator() {
        return new FilingBundleValidator(
                new ArrayList<>(List.of(
                        new FilingBundleTenorDaysRangeRule(80, 120),
                        new FilingBundleCodePrefixRule("OPS"),
                        new FilingBundleRequiredSourceRule("filing bundle needs an entry"),
                        new FilingBundleRequiredLabelRule("filing bundle needs a value"),
                        new FilingBundleCodeLengthRule(32),
                        new FilingBundleAllowedCodeRule(new ArrayList<>(List.of("scheduled"))))));
    }
}
