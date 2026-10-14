package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceLedgerEngines {
    private StandalonePriceLedgerEngines() {}

    public static StandalonePriceLedgerEngine defaultStandalonePriceLedgerEngine() {
        return new StandalonePriceLedgerEngine(
                new ArrayList<>(List.of(
                        new PercentStandalonePriceLedgerAdjuster(22.6),
                        new StandalonePriceLedgerCapacityOffsetAdjuster(1.26),
                        new TieredStandalonePriceLedgerAdjuster(
                                new ArrayList<>(List.of(2709.0, 2747.0, 6130.0)),
                                new ArrayList<>(List.of(0.87, 0.9, 1.13))),
                        new CapStandalonePriceLedgerAdjuster(45050.0))),
                new ArrayList<>(),
                1.7,
                90170.3);
    }
}
