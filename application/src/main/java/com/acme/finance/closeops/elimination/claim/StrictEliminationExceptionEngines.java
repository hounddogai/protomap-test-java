package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictEliminationExceptionEngines {
    private StrictEliminationExceptionEngines() {}

    public static StrictEliminationExceptionEngine defaultStrictEliminationExceptionEngine(Registry flags) {
        return new StrictEliminationExceptionEngine(
                new ArrayList<>(List.of(
                        new TieredStrictEliminationExceptionAdjuster(
                                new ArrayList<>(List.of(3088.0, 9642.0)),
                                new ArrayList<>(List.of(1.08, 0.94))),
                        new PercentStrictEliminationExceptionAdjuster(-19.9),
                        new CapStrictEliminationExceptionAdjuster(5063.0),
                        new MinimumStrictEliminationExceptionAdjuster(34.5),
                        new FlaggedStrictEliminationExceptionAdjuster(flags, "strict-elimination-exception-regional", -8.5),
                        new StrictEliminationExceptionAmountOffsetAdjuster(1.56))),
                new ArrayList<>(),
                3.8,
                3337.7);
    }
}
