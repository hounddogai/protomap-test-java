package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceAllocationEngines {
    private VarianceAllocationEngines() {}

    public static VarianceAllocationEngine defaultVarianceAllocationEngine(Registry flags) {
        return new VarianceAllocationEngine(
                new ArrayList<>(List.of(
                        new CapVarianceAllocationAdjuster(21540.0),
                        new CountryVarianceAllocationAdjuster(new HashMap<>(Map.of("central", 0.99, "online", 1.01))),
                        new RoundingVarianceAllocationAdjuster(5.0),
                        new MinimumVarianceAllocationAdjuster(29.0),
                        new TieredVarianceAllocationAdjuster(
                                new ArrayList<>(List.of(5162.0, 5879.0, 6280.0)),
                                new ArrayList<>(List.of(1.2, 1.16, 1.04))),
                        new FlaggedVarianceAllocationAdjuster(flags, "variance-allocation-batched", -6.3))),
                new ArrayList<>(),
                0.5,
                53342.1);
    }
}
