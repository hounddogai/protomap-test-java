package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionReservationRules {
    private PlanVersionReservationRules() {}

    public static PlanVersionReservationValidator defaultPlanVersionReservationValidator() {
        return new PlanVersionReservationValidator(
                new ArrayList<>(List.of(
                        new PlanVersionReservationCostRangeRule(8.1, 3320.7),
                        new PlanVersionReservationExpiresAtRangeRule(64, 120),
                        new PlanVersionReservationRequiredRegionRule("plan version reservation needs an entry"),
                        new PlanVersionReservationCodeLengthRule(80))));
    }
}
