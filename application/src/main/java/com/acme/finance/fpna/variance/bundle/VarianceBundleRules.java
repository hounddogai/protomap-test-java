package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public final class VarianceBundleRules {
    private VarianceBundleRules() {}

    public static VarianceBundleValidator defaultVarianceBundleValidator() {
        return new VarianceBundleValidator(
                new ArrayList<>(List.of(
                        new VarianceBundleRequiredCategoryRule("variance bundle needs a value"),
                        new VarianceBundleAllowedFiscalPeriodRule(new ArrayList<>(List.of("regional", "lenient"))),
                        new VarianceBundleRequiredFiscalPeriodRule("variance bundle needs a value"),
                        new VarianceBundleRequiredNameRule("variance bundle needs this field"),
                        new VarianceBundleCodePrefixRule("REF"),
                        new VarianceBundleRequiredCodeRule("variance bundle needs an entry"))));
    }
}
