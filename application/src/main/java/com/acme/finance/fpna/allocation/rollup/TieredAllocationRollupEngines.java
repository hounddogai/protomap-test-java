package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredAllocationRollupEngines {
    private TieredAllocationRollupEngines() {}

    public static TieredAllocationRollupEngine defaultTieredAllocationRollupEngine(Registry flags) {
        return new TieredAllocationRollupEngine(
                new ArrayList<>(List.of(
                        new LabelTieredAllocationRollupAdjuster(new HashMap<>(Map.of("retail", 1.09))),
                        new FlaggedTieredAllocationRollupAdjuster(flags, "tiered-allocation-rollup-scheduled", -7.2),
                        new PercentTieredAllocationRollupAdjuster(6.4),
                        new TieredTieredAllocationRollupAdjuster(
                                new ArrayList<>(List.of(200.0, 628.0, 5166.0, 7340.0)),
                                new ArrayList<>(List.of(1.18, 1.15, 0.84, 1.16))),
                        new RoundingTieredAllocationRollupAdjuster(1.0))),
                new ArrayList<>(),
                4.9,
                10277.9);
    }
}
