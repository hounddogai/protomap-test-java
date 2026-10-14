package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAccrualPlanRules {
    private RegionalAccrualPlanRules() {}

    public static RegionalAccrualPlanValidator defaultRegionalAccrualPlanValidator() {
        return new RegionalAccrualPlanValidator(
                new ArrayList<>(List.of(
                        new RegionalAccrualPlanRequiredCodeRule("regional accrual plan needs a value"),
                        new RegionalAccrualPlanBookingDateRangeRule(120, 86400),
                        new RegionalAccrualPlanRequiredTitleRule("regional accrual plan needs a value"))));
    }
}
