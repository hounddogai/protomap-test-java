package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedTaxReturnCheckpointEngines {
    private CappedTaxReturnCheckpointEngines() {}

    public static CappedTaxReturnCheckpointEngine defaultCappedTaxReturnCheckpointEngine(Registry flags) {
        return new CappedTaxReturnCheckpointEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedTaxReturnCheckpointAdjuster(flags, "capped-tax-return-checkpoint-batched", 6.8),
                        new MinimumCappedTaxReturnCheckpointAdjuster(44.1),
                        new RoundingCappedTaxReturnCheckpointAdjuster(1.0),
                        new CappedTaxReturnCheckpointTenorDaysOffsetAdjuster(0.1),
                        new CapCappedTaxReturnCheckpointAdjuster(34185.0),
                        new TieredCappedTaxReturnCheckpointAdjuster(
                                new ArrayList<>(List.of(229.0, 4890.0, 5527.0, 8260.0)),
                                new ArrayList<>(List.of(1.03, 1.05, 0.94, 1.15))))),
                new ArrayList<>(),
                4.0,
                18579.1);
    }
}
