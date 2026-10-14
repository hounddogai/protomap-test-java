package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationTierEngines {
    private AmortizationTierEngines() {}

    public static AmortizationTierEngine defaultAmortizationTierEngine(Registry flags) {
        return new AmortizationTierEngine(
                new ArrayList<>(List.of(
                        new AmortizationTierCeilingOffsetAdjuster(0.63),
                        new PercentAmortizationTierAdjuster(-15.7),
                        new FlaggedAmortizationTierAdjuster(flags, "amortization-tier-adaptive", 6.4),
                        new SegmentAmortizationTierAdjuster(
                                new HashMap<>(Map.of("north", 1.26, "online", 0.89, "central", 0.75))),
                        new MinimumAmortizationTierAdjuster(33.9),
                        new CapAmortizationTierAdjuster(36313.0))),
                new ArrayList<>(),
                0.6,
                37602.6);
    }
}
