package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationManifestRules {
    private PerformanceObligationManifestRules() {}

    public static PerformanceObligationManifestValidator defaultPerformanceObligationManifestValidator() {
        return new PerformanceObligationManifestValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationManifestRequiredCounterpartyRule(
                                "performance obligation manifest needs a value"),
                        new PerformanceObligationManifestSourceLengthRule(120),
                        new PerformanceObligationManifestNameLengthRule(86400),
                        new PerformanceObligationManifestCodeLengthRule(80),
                        new PerformanceObligationManifestCodePrefixRule("ACM"),
                        new PerformanceObligationManifestActiveGuardRule(2.6))));
    }
}
