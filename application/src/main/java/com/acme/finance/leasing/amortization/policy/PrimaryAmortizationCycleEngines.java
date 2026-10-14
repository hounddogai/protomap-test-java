package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryAmortizationCycleEngines {
    private PrimaryAmortizationCycleEngines() {}

    public static PrimaryAmortizationCycleEngine defaultPrimaryAmortizationCycleEngine(Registry flags) {
        return new PrimaryAmortizationCycleEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryAmortizationCycleAdjuster(
                                new ArrayList<>(List.of(2341.0, 2783.0, 5064.0)),
                                new ArrayList<>(List.of(1.09, 1.05, 0.8))),
                        new RoundingPrimaryAmortizationCycleAdjuster(1.0),
                        new TitlePrimaryAmortizationCycleAdjuster(
                                new HashMap<>(Map.of("east", 0.9, "west", 0.7, "central", 1.02))),
                        new FlaggedPrimaryAmortizationCycleAdjuster(flags, "primary-amortization-cycle-lenient", 5.5))),
                new ArrayList<>(),
                4.6,
                16934.7);
    }
}
