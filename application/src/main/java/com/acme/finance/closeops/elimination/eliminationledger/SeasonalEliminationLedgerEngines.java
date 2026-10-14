package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalEliminationLedgerEngines {
    private SeasonalEliminationLedgerEngines() {}

    public static SeasonalEliminationLedgerEngine defaultSeasonalEliminationLedgerEngine() {
        return new SeasonalEliminationLedgerEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalEliminationLedgerAdjuster(1.0),
                        new TieredSeasonalEliminationLedgerAdjuster(
                                new ArrayList<>(List.of(2675.0, 6135.0, 6410.0, 8712.0)),
                                new ArrayList<>(List.of(1.03, 0.95, 0.88, 1.2))),
                        new CapSeasonalEliminationLedgerAdjuster(26425.0))),
                new ArrayList<>(),
                3.8,
                93260.6);
    }
}
