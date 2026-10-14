package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public final class NavGroupRules {
    private NavGroupRules() {}

    public static NavGroupValidator defaultNavGroupValidator() {
        return new NavGroupValidator(
                new ArrayList<>(List.of(
                        new NavGroupQuantityRangeRule(86400, 86400),
                        new NavGroupCodePrefixRule("OPS"),
                        new NavGroupUnitLengthRule(86400),
                        new NavGroupRequiredUnitRule("nav group needs an entry"))));
    }
}
