package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class NavOverrideRules {
    private NavOverrideRules() {}

    public static NavOverrideValidator defaultNavOverrideValidator() {
        return new NavOverrideValidator(
                new ArrayList<>(List.of(
                        new NavOverrideCodeLengthRule(80),
                        new NavOverrideWeightRangeRule(1.5, 266.1),
                        new NavOverrideRequiredLedgerCodeRule("nav override needs an entry"),
                        new NavOverrideLabelLengthRule(32))));
    }
}
