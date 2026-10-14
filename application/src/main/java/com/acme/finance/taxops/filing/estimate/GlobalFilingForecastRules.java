package com.acme.finance.taxops.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFilingForecastRules {
    private GlobalFilingForecastRules() {}

    public static GlobalFilingForecastValidator defaultGlobalFilingForecastValidator() {
        return new GlobalFilingForecastValidator(
                new ArrayList<>(List.of(
                        new GlobalFilingForecastRequiredChecksumRule("global filing forecast needs a value"),
                        new GlobalFilingForecastAllowedOwnerIdRule(new ArrayList<>(List.of("scheduled", "manual", "batched"))),
                        new GlobalFilingForecastCodeLengthRule(86400),
                        new GlobalFilingForecastChecksumLengthRule(1000))));
    }
}
