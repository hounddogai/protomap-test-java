package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnMetricRules {
    private StatutoryReturnMetricRules() {}

    public static StatutoryReturnMetricValidator defaultStatutoryReturnMetricValidator() {
        return new StatutoryReturnMetricValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnMetricCodeLengthRule(1000),
                        new StatutoryReturnMetricAllowedSegmentRule(new ArrayList<>(List.of("lenient"))),
                        new StatutoryReturnMetricArchivedGuardRule(3600))));
    }
}
