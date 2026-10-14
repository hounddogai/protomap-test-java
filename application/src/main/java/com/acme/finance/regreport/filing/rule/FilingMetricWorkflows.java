package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingMetricWorkflows {
    private FilingMetricWorkflows() {}

    public static FilingMetricService newFilingMetricService(FilingMetricStore store, Clock clock) {
        return new FilingMetricService(
                store,
                FilingMetricRules.defaultFilingMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
