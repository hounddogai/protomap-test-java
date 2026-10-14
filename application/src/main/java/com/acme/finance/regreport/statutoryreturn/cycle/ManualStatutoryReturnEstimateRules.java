package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ManualStatutoryReturnEstimateRules {
    private ManualStatutoryReturnEstimateRules() {}

    public static ManualStatutoryReturnEstimateValidator defaultManualStatutoryReturnEstimateValidator() {
        return new ManualStatutoryReturnEstimateValidator(
                new ArrayList<>(List.of(
                        new ManualStatutoryReturnEstimateDurationMinutesRangeRule(64, 86400),
                        new ManualStatutoryReturnEstimateCodePrefixRule("X"),
                        new ManualStatutoryReturnEstimateExternalRefLengthRule(32),
                        new ManualStatutoryReturnEstimateRequiredNameRule("manual statutory return estimate needs a value"),
                        new ManualStatutoryReturnEstimateAllowedCurrencyRule(new ArrayList<>(List.of("seasonal"))),
                        new ManualStatutoryReturnEstimateRequiredExternalRefRule(
                                "manual statutory return estimate needs a value"))));
    }
}
