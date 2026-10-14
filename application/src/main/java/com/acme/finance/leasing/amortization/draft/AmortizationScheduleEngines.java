package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationScheduleEngines {
    private AmortizationScheduleEngines() {}

    public static AmortizationScheduleEngine defaultAmortizationScheduleEngine(Registry flags) {
        return new AmortizationScheduleEngine(
                new ArrayList<>(List.of(
                        new CapAmortizationScheduleAdjuster(31075.0),
                        new FlaggedAmortizationScheduleAdjuster(flags, "amortization-schedule-regional", -1.6),
                        new SegmentAmortizationScheduleAdjuster(new HashMap<>(Map.of("east", 1.25))))),
                new ArrayList<>(),
                2.1,
                95947.5);
    }
}
