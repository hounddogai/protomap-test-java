package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledAmortizationAssignmentEngines {
    private ScheduledAmortizationAssignmentEngines() {}

    public static ScheduledAmortizationAssignmentEngine defaultScheduledAmortizationAssignmentEngine(Registry flags) {
        return new ScheduledAmortizationAssignmentEngine(
                new ArrayList<>(List.of(
                        new CapScheduledAmortizationAssignmentAdjuster(17364.0),
                        new ScheduledAmortizationAssignmentGraceDaysOffsetAdjuster(1.48),
                        new PercentScheduledAmortizationAssignmentAdjuster(22.1),
                        new FlaggedScheduledAmortizationAssignmentAdjuster(
                                flags,
                                "scheduled-amortization-assignment-lenient",
                                0.5),
                        new LocaleScheduledAmortizationAssignmentAdjuster(
                                new HashMap<>(Map.of("east", 0.78, "online", 1.33, "west", 0.71))),
                        new TieredScheduledAmortizationAssignmentAdjuster(
                                new ArrayList<>(List.of(2257.0, 7848.0)),
                                new ArrayList<>(List.of(0.96, 1.02))))),
                new ArrayList<>(),
                4.3,
                40126.4);
    }
}
