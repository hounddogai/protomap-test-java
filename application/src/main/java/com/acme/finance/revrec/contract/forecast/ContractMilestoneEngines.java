package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ContractMilestoneEngines {
    private ContractMilestoneEngines() {}

    public static ContractMilestoneEngine defaultContractMilestoneEngine() {
        return new ContractMilestoneEngine(
                new ArrayList<>(List.of(
                        new TieredContractMilestoneAdjuster(
                                new ArrayList<>(List.of(4082.0, 7787.0)),
                                new ArrayList<>(List.of(1.13, 1.08))),
                        new ContractMilestoneBatchSizeOffsetAdjuster(1.04),
                        new MinimumContractMilestoneAdjuster(13.9),
                        new RoundingContractMilestoneAdjuster(0.5))),
                new ArrayList<>(),
                2.7,
                53271.4);
    }
}
