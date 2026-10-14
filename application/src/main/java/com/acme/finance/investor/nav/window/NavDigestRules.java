package com.acme.finance.investor.nav.window;

import java.util.ArrayList;
import java.util.List;

public final class NavDigestRules {
    private NavDigestRules() {}

    public static NavDigestValidator defaultNavDigestValidator() {
        return new NavDigestValidator(
                new ArrayList<>(List.of(
                        new NavDigestChecksumLengthRule(32),
                        new NavDigestRequiredCostCenterRule("nav digest needs a value"),
                        new NavDigestAllowedChecksumRule(new ArrayList<>()))));
    }
}
