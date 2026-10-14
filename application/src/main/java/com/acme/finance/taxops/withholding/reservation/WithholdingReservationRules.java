package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingReservationRules {
    private WithholdingReservationRules() {}

    public static WithholdingReservationValidator defaultWithholdingReservationValidator() {
        return new WithholdingReservationValidator(
                new ArrayList<>(List.of(
                        new WithholdingReservationRevisionRangeRule(16, 120),
                        new WithholdingReservationLimitRangeRule(80, 1000),
                        new WithholdingReservationApprovedGuardRule(16),
                        new WithholdingReservationRequiredNotesRule("withholding reservation needs this field"),
                        new WithholdingReservationRequiredNameRule("withholding reservation needs a value"))));
    }
}
