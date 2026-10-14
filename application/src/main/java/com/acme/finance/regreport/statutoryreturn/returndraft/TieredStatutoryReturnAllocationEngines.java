package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredStatutoryReturnAllocationEngines {
    private TieredStatutoryReturnAllocationEngines() {}

    public static TieredStatutoryReturnAllocationEngine defaultTieredStatutoryReturnAllocationEngine(Registry flags) {
        return new TieredStatutoryReturnAllocationEngine(
                new ArrayList<>(List.of(
                        new FlaggedTieredStatutoryReturnAllocationAdjuster(
                                flags,
                                "tiered-statutory-return-allocation-scheduled",
                                3.8),
                        new SegmentTieredStatutoryReturnAllocationAdjuster(
                                new HashMap<>(Map.of("central", 0.79, "online", 1.07))),
                        new CapTieredStatutoryReturnAllocationAdjuster(30335.0),
                        new PercentTieredStatutoryReturnAllocationAdjuster(3.0),
                        new TieredTieredStatutoryReturnAllocationAdjuster(
                                new ArrayList<>(List.of(57.0, 585.0, 5578.0, 8312.0)),
                                new ArrayList<>(List.of(1.02, 0.92, 1.03, 1.13))),
                        new RoundingTieredStatutoryReturnAllocationAdjuster(5.0))),
                new ArrayList<>(),
                0.9,
                73329.6);
    }
}
