package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public final class LenientPerformanceObligationProfileRules {
    private LenientPerformanceObligationProfileRules() {}

    public static LenientPerformanceObligationProfileValidator defaultLenientPerformanceObligationProfileValidator() {
        return new LenientPerformanceObligationProfileValidator(
                new ArrayList<>(List.of(
                        new LenientPerformanceObligationProfileCodePrefixRule("Q"),
                        new LenientPerformanceObligationProfileAllowedNameRule(new ArrayList<>(List.of("capped"))),
                        new LenientPerformanceObligationProfileNameLengthRule(86400),
                        new LenientPerformanceObligationProfileRequiredEntityCodeRule(
                                "lenient performance obligation profile needs a value"))));
    }
}
