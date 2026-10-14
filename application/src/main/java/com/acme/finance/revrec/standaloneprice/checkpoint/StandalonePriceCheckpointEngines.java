package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceCheckpointEngines {
    private StandalonePriceCheckpointEngines() {}

    public static StandalonePriceCheckpointEngine defaultStandalonePriceCheckpointEngine() {
        return new StandalonePriceCheckpointEngine(
                new ArrayList<>(List.of(
                        new PercentStandalonePriceCheckpointAdjuster(-3.8),
                        new CapStandalonePriceCheckpointAdjuster(7622.0),
                        new MinimumStandalonePriceCheckpointAdjuster(5.4),
                        new RoundingStandalonePriceCheckpointAdjuster(0.05),
                        new StandalonePriceCheckpointAttemptsOffsetAdjuster(0.97))),
                new ArrayList<>(),
                4.6,
                99801.4);
    }
}
