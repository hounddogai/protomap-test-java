package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientConsolidationAllocationEngines {
    private LenientConsolidationAllocationEngines() {}

    public static LenientConsolidationAllocationEngine defaultLenientConsolidationAllocationEngine(Registry flags) {
        return new LenientConsolidationAllocationEngine(
                new ArrayList<>(List.of(
                        new NameLenientConsolidationAllocationAdjuster(new HashMap<>(Map.of("south", 1.38))),
                        new PercentLenientConsolidationAllocationAdjuster(-7.1),
                        new FlaggedLenientConsolidationAllocationAdjuster(
                                flags,
                                "lenient-consolidation-allocation-primary",
                                -9.9),
                        new TieredLenientConsolidationAllocationAdjuster(
                                new ArrayList<>(List.of(257.0, 3362.0, 5588.0, 7108.0)),
                                new ArrayList<>(List.of(0.88, 0.84, 0.98, 1.03))))),
                new ArrayList<>(),
                1.5,
                39571.4);
    }
}
