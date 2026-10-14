package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public final class ForecastProposalRules {
    private ForecastProposalRules() {}

    public static ForecastProposalValidator defaultForecastProposalValidator() {
        return new ForecastProposalValidator(
                new ArrayList<>(List.of(
                        new ForecastProposalLabelLengthRule(32),
                        new ForecastProposalCodeLengthRule(1000),
                        new ForecastProposalRetriesRangeRule(16, 64))));
    }
}
