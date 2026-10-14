package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioReservationRules {
    private ScenarioReservationRules() {}

    public static ScenarioReservationValidator defaultScenarioReservationValidator() {
        return new ScenarioReservationValidator(
                new ArrayList<>(List.of(
                        new ScenarioReservationCeilingRangeRule(1.9, 2212.2),
                        new ScenarioReservationTitleLengthRule(16),
                        new ScenarioReservationRequiredTitleRule("scenario reservation needs this field"),
                        new ScenarioReservationUpdatedAtRangeRule(16, 120),
                        new ScenarioReservationRequiredCodeRule("scenario reservation needs an entry"),
                        new ScenarioReservationTaxRateRangeRule(9.2, 2729.6))));
    }
}
