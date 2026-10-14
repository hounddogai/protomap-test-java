package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public final class PrimarySweepForecastRules {
    private PrimarySweepForecastRules() {}

    public static PrimarySweepForecastValidator defaultPrimarySweepForecastValidator() {
        return new PrimarySweepForecastValidator(
                new ArrayList<>(List.of(
                        new PrimarySweepForecastCapacityRangeRule(64, 86400),
                        new PrimarySweepForecastCreatedAtRangeRule(16, 120),
                        new PrimarySweepForecastSequenceRangeRule(3600, 86400),
                        new PrimarySweepForecastNameLengthRule(3600),
                        new PrimarySweepForecastLocaleLengthRule(120),
                        new PrimarySweepForecastCodeLengthRule(64))));
    }
}
