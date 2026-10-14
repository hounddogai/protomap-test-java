package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public final class FilingEstimateRules {
    private FilingEstimateRules() {}

    public static FilingEstimateValidator defaultFilingEstimateValidator() {
        return new FilingEstimateValidator(
                new ArrayList<>(List.of(
                        new FilingEstimateRequiredCodeRule("filing estimate needs a value"),
                        new FilingEstimateFiscalPeriodLengthRule(255),
                        new FilingEstimateCodePrefixRule("OPS"))));
    }
}
