package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryContractCycleEngines {
    private PrimaryContractCycleEngines() {}

    public static PrimaryContractCycleEngine defaultPrimaryContractCycleEngine() {
        return new PrimaryContractCycleEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryContractCycleAdjuster(-11.0),
                        new TieredPrimaryContractCycleAdjuster(
                                new ArrayList<>(List.of(1286.0, 4370.0, 5708.0, 9559.0)),
                                new ArrayList<>(List.of(0.84, 1.12, 0.85, 1.03))),
                        new RoundingPrimaryContractCycleAdjuster(0.5),
                        new MinimumPrimaryContractCycleAdjuster(19.0),
                        new CapPrimaryContractCycleAdjuster(38848.0),
                        new TitlePrimaryContractCycleAdjuster(
                                new HashMap<>(Map.of("north", 1.12, "south", 0.8, "retail", 1.32))))),
                new ArrayList<>(),
                4.7,
                86065.6);
    }
}
