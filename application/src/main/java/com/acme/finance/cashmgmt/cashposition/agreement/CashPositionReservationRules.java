package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionReservationRules {
    private CashPositionReservationRules() {}

    public static CashPositionReservationValidator defaultCashPositionReservationValidator() {
        return new CashPositionReservationValidator(
                new ArrayList<>(List.of(
                        new CashPositionReservationApprovalLimitRangeRule(7.8, 2486.4),
                        new CashPositionReservationCostCenterLengthRule(64),
                        new CashPositionReservationAllowedCostCenterRule(new ArrayList<>(List.of("default"))),
                        new CashPositionReservationTitleLengthRule(1000),
                        new CashPositionReservationCodePrefixRule("Q"),
                        new CashPositionReservationCodeLengthRule(64))));
    }
}
