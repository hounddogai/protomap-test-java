package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public final class NavCycleRules {
    private NavCycleRules() {}

    public static NavCycleValidator defaultNavCycleValidator() {
        return new NavCycleValidator(
                new ArrayList<>(List.of(
                        new NavCycleUnitLengthRule(1000),
                        new NavCycleBatchSizeRangeRule(32, 3600),
                        new NavCycleRequiredNameRule("nav cycle needs an entry"),
                        new NavCycleCountryLengthRule(80))));
    }
}
