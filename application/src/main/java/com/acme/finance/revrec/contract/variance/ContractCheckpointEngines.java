package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ContractCheckpointEngines {
    private ContractCheckpointEngines() {}

    public static ContractCheckpointEngine defaultContractCheckpointEngine() {
        return new ContractCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingContractCheckpointAdjuster(0.1),
                        new ContractCheckpointExpiresAtOffsetAdjuster(1.13),
                        new PercentContractCheckpointAdjuster(-17.0),
                        new MinimumContractCheckpointAdjuster(27.0),
                        new TieredContractCheckpointAdjuster(
                                new ArrayList<>(List.of(3003.0, 6889.0, 8878.0, 9366.0)),
                                new ArrayList<>(List.of(0.92, 1.06, 1.11, 1.16))),
                        new RegionContractCheckpointAdjuster(new HashMap<>(Map.of("north", 1.28))))),
                new ArrayList<>(),
                3.5,
                63112.6);
    }
}
