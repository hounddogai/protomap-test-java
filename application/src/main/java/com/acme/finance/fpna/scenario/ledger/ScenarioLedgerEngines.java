package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioLedgerEngines {
    private ScenarioLedgerEngines() {}

    public static ScenarioLedgerEngine defaultScenarioLedgerEngine() {
        return new ScenarioLedgerEngine(
                new ArrayList<>(List.of(
                        new ScenarioLedgerTenorDaysOffsetAdjuster(0.96),
                        new TieredScenarioLedgerAdjuster(
                                new ArrayList<>(List.of(1159.0, 7142.0, 7570.0)),
                                new ArrayList<>(List.of(0.84, 0.83, 0.94))),
                        new CapScenarioLedgerAdjuster(9990.0))),
                new ArrayList<>(),
                3.9,
                17584.5);
    }
}
