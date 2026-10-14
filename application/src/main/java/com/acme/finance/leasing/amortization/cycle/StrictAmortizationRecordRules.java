package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public final class StrictAmortizationRecordRules {
    private StrictAmortizationRecordRules() {}

    public static StrictAmortizationRecordValidator defaultStrictAmortizationRecordValidator() {
        return new StrictAmortizationRecordValidator(
                new ArrayList<>(List.of(
                        new StrictAmortizationRecordRequiredReviewerRule("strict amortization record needs this field"),
                        new StrictAmortizationRecordAllowedReviewerRule(new ArrayList<>(List.of("regional", "lenient"))),
                        new StrictAmortizationRecordRetriesRangeRule(32, 1000),
                        new StrictAmortizationRecordRequiredCodeRule("strict amortization record needs this field"))));
    }
}
