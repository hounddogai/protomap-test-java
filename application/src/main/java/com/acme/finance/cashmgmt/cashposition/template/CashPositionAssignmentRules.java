package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionAssignmentRules {
    private CashPositionAssignmentRules() {}

    public static CashPositionAssignmentValidator defaultCashPositionAssignmentValidator() {
        return new CashPositionAssignmentValidator(
                new ArrayList<>(List.of(
                        new CashPositionAssignmentCodeLengthRule(86400),
                        new CashPositionAssignmentRequiredUnitRule("cash position assignment needs a value"),
                        new CashPositionAssignmentRequiredLabelRule("cash position assignment needs this field"),
                        new CashPositionAssignmentTenorDaysRangeRule(32, 1000),
                        new CashPositionAssignmentInterestRateRangeRule(4.2, 1064.3),
                        new CashPositionAssignmentRequiredCodeRule("cash position assignment needs a value"))));
    }
}
