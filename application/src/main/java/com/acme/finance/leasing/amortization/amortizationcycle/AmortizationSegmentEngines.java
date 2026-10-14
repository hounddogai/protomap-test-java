package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationSegmentEngines {
    private AmortizationSegmentEngines() {}

    public static AmortizationSegmentEngine defaultAmortizationSegmentEngine(Registry flags) {
        return new AmortizationSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredAmortizationSegmentAdjuster(
                                new ArrayList<>(List.of(2982.0, 4460.0)),
                                new ArrayList<>(List.of(1.0, 0.86))),
                        new UnitAmortizationSegmentAdjuster(new HashMap<>(Map.of("east", 1.14, "central", 1.33))),
                        new AmortizationSegmentMarginOffsetAdjuster(0.38),
                        new MinimumAmortizationSegmentAdjuster(35.3),
                        new FlaggedAmortizationSegmentAdjuster(flags, "amortization-segment-scheduled", 4.4),
                        new CapAmortizationSegmentAdjuster(45916.0))),
                new ArrayList<>(),
                1.8,
                30219.9);
    }
}
