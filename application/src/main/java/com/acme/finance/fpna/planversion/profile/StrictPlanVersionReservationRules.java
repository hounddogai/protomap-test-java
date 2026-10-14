package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public final class StrictPlanVersionReservationRules {
    private StrictPlanVersionReservationRules() {}

    public static StrictPlanVersionReservationValidator defaultStrictPlanVersionReservationValidator() {
        return new StrictPlanVersionReservationValidator(
                new ArrayList<>(List.of(
                        new StrictPlanVersionReservationCodePrefixRule("ACM"),
                        new StrictPlanVersionReservationRevisionRangeRule(32, 255),
                        new StrictPlanVersionReservationVersionRangeRule(32, 120),
                        new StrictPlanVersionReservationRequiredCodeRule("strict plan version reservation needs this field"),
                        new StrictPlanVersionReservationRequiredTitleRule("strict plan version reservation needs a value"))));
    }
}
