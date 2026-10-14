package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public final class ManualStatutoryReturnScoreRules {
    private ManualStatutoryReturnScoreRules() {}

    public static ManualStatutoryReturnScoreValidator defaultManualStatutoryReturnScoreValidator() {
        return new ManualStatutoryReturnScoreValidator(
                new ArrayList<>(List.of(
                        new ManualStatutoryReturnScoreFiscalPeriodLengthRule(1000),
                        new ManualStatutoryReturnScoreCodeLengthRule(16),
                        new ManualStatutoryReturnScoreAllowedLabelRule(new ArrayList<>()),
                        new ManualStatutoryReturnScoreRequiredLabelRule("manual statutory return score needs a value"))));
    }
}
