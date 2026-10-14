package com.acme.finance.investor.nav.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class NavWindowRules {
    private NavWindowRules() {}

    public static NavWindowValidator defaultNavWindowValidator() {
        return new NavWindowValidator(
                new ArrayList<>(List.of(
                        new NavWindowChecksumLengthRule(16),
                        new NavWindowRequiredCodeRule("nav window needs this field"),
                        new NavWindowLabelLengthRule(86400),
                        new NavWindowVersionRangeRule(120, 1000),
                        new NavWindowLocaleLengthRule(1000))));
    }
}
