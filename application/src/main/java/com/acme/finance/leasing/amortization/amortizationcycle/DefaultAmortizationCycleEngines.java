package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultAmortizationCycleEngines {
    private DefaultAmortizationCycleEngines() {}

    public static DefaultAmortizationCycleEngine defaultDefaultAmortizationCycleEngine(Registry flags) {
        return new DefaultAmortizationCycleEngine(
                new ArrayList<>(List.of(
                        new RegionDefaultAmortizationCycleAdjuster(new HashMap<>(Map.of("central", 0.77, "south", 1.35))),
                        new CapDefaultAmortizationCycleAdjuster(34879.0),
                        new RoundingDefaultAmortizationCycleAdjuster(0.5),
                        new FlaggedDefaultAmortizationCycleAdjuster(flags, "default-amortization-cycle-rolling", -8.6),
                        new TieredDefaultAmortizationCycleAdjuster(
                                new ArrayList<>(List.of(154.0, 1742.0, 2739.0, 9484.0)),
                                new ArrayList<>(List.of(0.96, 0.94, 0.92, 0.83))),
                        new MinimumDefaultAmortizationCycleAdjuster(40.8))),
                new ArrayList<>(),
                3.4,
                93974.2);
    }
}
