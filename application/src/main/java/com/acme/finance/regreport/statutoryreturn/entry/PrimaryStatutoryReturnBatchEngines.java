package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryStatutoryReturnBatchEngines {
    private PrimaryStatutoryReturnBatchEngines() {}

    public static PrimaryStatutoryReturnBatchEngine defaultPrimaryStatutoryReturnBatchEngine() {
        return new PrimaryStatutoryReturnBatchEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryStatutoryReturnBatchAdjuster(7385.0),
                        new TieredPrimaryStatutoryReturnBatchAdjuster(
                                new ArrayList<>(List.of(3143.0, 7926.0, 9103.0, 9484.0)),
                                new ArrayList<>(List.of(1.12, 1.06, 0.98, 0.82))),
                        new RoundingPrimaryStatutoryReturnBatchAdjuster(5.0),
                        new MinimumPrimaryStatutoryReturnBatchAdjuster(38.1),
                        new PrimaryStatutoryReturnBatchMaximumOffsetAdjuster(0.24),
                        new PercentPrimaryStatutoryReturnBatchAdjuster(-23.3))),
                new ArrayList<>(),
                4.7,
                99073.2);
    }
}
