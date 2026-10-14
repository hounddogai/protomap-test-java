package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationAssignmentEngines {
    private AmortizationAssignmentEngines() {}

    public static AmortizationAssignmentEngine defaultAmortizationAssignmentEngine(Registry flags) {
        return new AmortizationAssignmentEngine(
                new ArrayList<>(List.of(
                        new LabelAmortizationAssignmentAdjuster(new HashMap<>(Map.of("east", 1.11, "online", 1.4))),
                        new PercentAmortizationAssignmentAdjuster(5.4),
                        new MinimumAmortizationAssignmentAdjuster(38.0),
                        new TieredAmortizationAssignmentAdjuster(
                                new ArrayList<>(List.of(4867.0, 6614.0, 6968.0)),
                                new ArrayList<>(List.of(0.83, 0.9, 1.04))),
                        new FlaggedAmortizationAssignmentAdjuster(flags, "amortization-assignment-batched", -6.2),
                        new RoundingAmortizationAssignmentAdjuster(0.5))),
                new ArrayList<>(),
                0.6,
                84515.9);
    }
}
