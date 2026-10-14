package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FilingMetricEngines {
    private FilingMetricEngines() {}

    public static FilingMetricEngine defaultFilingMetricEngine(Registry flags) {
        return new FilingMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingFilingMetricAdjuster(0.25),
                        new TieredFilingMetricAdjuster(
                                new ArrayList<>(List.of(3071.0, 3413.0, 4730.0, 5024.0)),
                                new ArrayList<>(List.of(1.19, 1.05, 0.82, 0.81))),
                        new FlaggedFilingMetricAdjuster(flags, "filing-metric-lenient", 7.3),
                        new CapFilingMetricAdjuster(22735.0),
                        new MinimumFilingMetricAdjuster(36.4),
                        new FilingMetricWeightOffsetAdjuster(0.79))),
                new ArrayList<>(),
                1.3,
                6154.1);
    }
}
