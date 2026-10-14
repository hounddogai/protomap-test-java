package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public final class CappedRemeasurementSummaryRules {
    private CappedRemeasurementSummaryRules() {}

    public static CappedRemeasurementSummaryValidator defaultCappedRemeasurementSummaryValidator() {
        return new CappedRemeasurementSummaryValidator(
                new ArrayList<>(List.of(
                        new CappedRemeasurementSummaryLocaleLengthRule(64),
                        new CappedRemeasurementSummaryLabelLengthRule(3600),
                        new CappedRemeasurementSummaryAllowedCodeRule(new ArrayList<>(List.of("strict", "rolling"))),
                        new CappedRemeasurementSummaryRequiredLocaleRule("capped remeasurement summary needs an entry"))));
    }
}
