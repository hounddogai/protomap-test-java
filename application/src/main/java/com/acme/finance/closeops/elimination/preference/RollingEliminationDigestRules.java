package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public final class RollingEliminationDigestRules {
    private RollingEliminationDigestRules() {}

    public static RollingEliminationDigestValidator defaultRollingEliminationDigestValidator() {
        return new RollingEliminationDigestValidator(
                new ArrayList<>(List.of(
                        new RollingEliminationDigestRequiredChannelRule("rolling elimination digest needs an entry"),
                        new RollingEliminationDigestStartsAtRangeRule(64, 86400),
                        new RollingEliminationDigestTenorDaysRangeRule(3600, 86400))));
    }
}
