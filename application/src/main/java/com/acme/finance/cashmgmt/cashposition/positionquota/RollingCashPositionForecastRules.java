package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public final class RollingCashPositionForecastRules {
    private RollingCashPositionForecastRules() {}

    public static RollingCashPositionForecastValidator defaultRollingCashPositionForecastValidator() {
        return new RollingCashPositionForecastValidator(
                new ArrayList<>(List.of(
                        new RollingCashPositionForecastRequiredTitleRule("rolling cash position forecast needs an entry"),
                        new RollingCashPositionForecastRequiredCodeRule("rolling cash position forecast needs this field"),
                        new RollingCashPositionForecastAllowedTitleRule(new ArrayList<>(List.of("tiered", "legacy"))))));
    }
}
