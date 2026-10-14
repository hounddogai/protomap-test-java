package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public final class NavBundleRules {
    private NavBundleRules() {}

    public static NavBundleValidator defaultNavBundleValidator() {
        return new NavBundleValidator(
                new ArrayList<>(List.of(
                        new NavBundleRequiredNameRule("nav bundle needs this field"),
                        new NavBundleChecksumLengthRule(64),
                        new NavBundleCostRangeRule(0.7, 2265.6))));
    }
}
