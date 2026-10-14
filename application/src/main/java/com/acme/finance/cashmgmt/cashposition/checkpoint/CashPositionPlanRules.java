package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionPlanRules {
    private CashPositionPlanRules() {}

    public static CashPositionPlanValidator defaultCashPositionPlanValidator() {
        return new CashPositionPlanValidator(
                new ArrayList<>(List.of(
                        new CashPositionPlanFloorValueRangeRule(1.1, 1952.6),
                        new CashPositionPlanRequiredTitleRule("cash position plan needs a value"),
                        new CashPositionPlanRequiredLocaleRule("cash position plan needs this field"),
                        new CashPositionPlanAllowedCodeRule(new ArrayList<>()))));
    }
}
