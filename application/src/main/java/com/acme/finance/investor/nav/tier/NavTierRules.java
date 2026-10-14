package com.acme.finance.investor.nav.tier;

import java.util.ArrayList;
import java.util.List;

public final class NavTierRules {
    private NavTierRules() {}

    public static NavTierValidator defaultNavTierValidator() {
        return new NavTierValidator(
                new ArrayList<>(List.of(
                        new NavTierAllowedEntityCodeRule(new ArrayList<>(List.of("pending"))),
                        new NavTierUpdatedAtRangeRule(3600, 3600),
                        new NavTierRequiredEntityCodeRule("nav tier needs an entry"),
                        new NavTierCapacityRangeRule(80, 255))));
    }
}
