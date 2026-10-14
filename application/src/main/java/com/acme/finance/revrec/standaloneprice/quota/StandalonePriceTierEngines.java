package com.acme.finance.revrec.standaloneprice.quota;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceTierEngines {
    private StandalonePriceTierEngines() {}

    public static StandalonePriceTierEngine defaultStandalonePriceTierEngine() {
        return new StandalonePriceTierEngine(
                new ArrayList<>(List.of(
                        new TieredStandalonePriceTierAdjuster(
                                new ArrayList<>(List.of(443.0, 5448.0)),
                                new ArrayList<>(List.of(1.13, 0.81))),
                        new PercentStandalonePriceTierAdjuster(4.9),
                        new MinimumStandalonePriceTierAdjuster(35.1),
                        new RoundingStandalonePriceTierAdjuster(0.5))),
                new ArrayList<>(),
                3.6,
                24296.0);
    }
}
