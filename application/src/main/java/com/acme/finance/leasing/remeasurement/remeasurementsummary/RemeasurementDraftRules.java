package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementDraftRules {
    private RemeasurementDraftRules() {}

    public static RemeasurementDraftValidator defaultRemeasurementDraftValidator() {
        return new RemeasurementDraftValidator(
                new ArrayList<>(List.of(
                        new RemeasurementDraftRequiredCodeRule("remeasurement draft needs an entry"),
                        new RemeasurementDraftMaximumRangeRule(5.0, 4594.5),
                        new RemeasurementDraftPrincipalRangeRule(6.3, 3418.2),
                        new RemeasurementDraftScoreRangeRule(4.2, 3103.0),
                        new RemeasurementDraftAllowedNameRule(new ArrayList<>(List.of("global", "legacy"))))));
    }
}
