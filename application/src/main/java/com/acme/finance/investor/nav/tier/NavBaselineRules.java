package com.acme.finance.investor.nav.tier;

import java.util.ArrayList;
import java.util.List;

public final class NavBaselineRules {
    private NavBaselineRules() {}

    public static NavBaselineValidator defaultNavBaselineValidator() {
        return new NavBaselineValidator(
                new ArrayList<>(List.of(
                        new NavBaselineExposureRangeRule(9.9, 785.6),
                        new NavBaselineCodeLengthRule(86400),
                        new NavBaselineAllowedLocaleRule(new ArrayList<>(List.of("pending", "rolling"))))));
    }
}
