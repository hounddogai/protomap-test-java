package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementScoreRules {
    private RemeasurementScoreRules() {}

    public static RemeasurementScoreValidator defaultRemeasurementScoreValidator() {
        return new RemeasurementScoreValidator(
                new ArrayList<>(List.of(
                        new RemeasurementScoreCodeLengthRule(80),
                        new RemeasurementScoreFiscalPeriodLengthRule(80),
                        new RemeasurementScoreVersionRangeRule(32, 3600))));
    }
}
