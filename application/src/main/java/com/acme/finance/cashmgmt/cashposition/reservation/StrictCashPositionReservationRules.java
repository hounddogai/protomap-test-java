package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public final class StrictCashPositionReservationRules {
    private StrictCashPositionReservationRules() {}

    public static StrictCashPositionReservationValidator defaultStrictCashPositionReservationValidator() {
        return new StrictCashPositionReservationValidator(
                new ArrayList<>(List.of(
                        new StrictCashPositionReservationCodeLengthRule(80),
                        new StrictCashPositionReservationActiveGuardRule(64),
                        new StrictCashPositionReservationCreatedAtRangeRule(80, 86400),
                        new StrictCashPositionReservationLabelLengthRule(80))));
    }
}
