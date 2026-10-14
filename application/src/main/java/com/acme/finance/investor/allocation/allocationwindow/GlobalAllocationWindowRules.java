package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAllocationWindowRules {
    private GlobalAllocationWindowRules() {}

    public static GlobalAllocationWindowValidator defaultGlobalAllocationWindowValidator() {
        return new GlobalAllocationWindowValidator(
                new ArrayList<>(List.of(
                        new GlobalAllocationWindowMaximumRangeRule(9.3, 4683.9),
                        new GlobalAllocationWindowRequiredCodeRule("global allocation window needs this field"),
                        new GlobalAllocationWindowAllowedLocaleRule(new ArrayList<>(List.of("global", "global", "default"))),
                        new GlobalAllocationWindowLocaleLengthRule(64),
                        new GlobalAllocationWindowRequiredLocaleRule("global allocation window needs an entry"))));
    }
}
