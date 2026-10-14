package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.List;

public final class StrictCapitalCallMappingEngines {
    private StrictCapitalCallMappingEngines() {}

    public static StrictCapitalCallMappingEngine defaultStrictCapitalCallMappingEngine() {
        return new StrictCapitalCallMappingEngine(
                new ArrayList<>(List.of(
                        new PercentStrictCapitalCallMappingAdjuster(-15.0),
                        new TieredStrictCapitalCallMappingAdjuster(
                                new ArrayList<>(List.of(4350.0, 7618.0)),
                                new ArrayList<>(List.of(1.08, 0.88))),
                        new RoundingStrictCapitalCallMappingAdjuster(0.1),
                        new MinimumStrictCapitalCallMappingAdjuster(34.6))),
                new ArrayList<>(),
                0.6,
                17486.6);
    }
}
