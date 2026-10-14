package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimarySweepTierEngines {
    private PrimarySweepTierEngines() {}

    public static PrimarySweepTierEngine defaultPrimarySweepTierEngine(Registry flags) {
        return new PrimarySweepTierEngine(
                new ArrayList<>(List.of(
                        new CapPrimarySweepTierAdjuster(42967.0),
                        new TieredPrimarySweepTierAdjuster(
                                new ArrayList<>(List.of(164.0, 3923.0, 6053.0)),
                                new ArrayList<>(List.of(0.93, 0.86, 1.1))),
                        new FlaggedPrimarySweepTierAdjuster(flags, "primary-sweep-tier-strict", -4.2),
                        new LabelPrimarySweepTierAdjuster(new HashMap<>(Map.of("retail", 0.8))),
                        new RoundingPrimarySweepTierAdjuster(5.0),
                        new PercentPrimarySweepTierAdjuster(-11.7))),
                new ArrayList<>(),
                4.9,
                18651.9);
    }
}
