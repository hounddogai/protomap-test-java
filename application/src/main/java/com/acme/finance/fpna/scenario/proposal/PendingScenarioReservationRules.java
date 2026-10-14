package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public final class PendingScenarioReservationRules {
    private PendingScenarioReservationRules() {}

    public static PendingScenarioReservationValidator defaultPendingScenarioReservationValidator() {
        return new PendingScenarioReservationValidator(
                new ArrayList<>(List.of(
                        new PendingScenarioReservationRequiredCodeRule("pending scenario reservation needs this field"),
                        new PendingScenarioReservationQuantityRangeRule(16, 3600),
                        new PendingScenarioReservationRequiredLabelRule("pending scenario reservation needs an entry"),
                        new PendingScenarioReservationLabelLengthRule(1000),
                        new PendingScenarioReservationEndsAtRangeRule(80, 1000))));
    }
}
