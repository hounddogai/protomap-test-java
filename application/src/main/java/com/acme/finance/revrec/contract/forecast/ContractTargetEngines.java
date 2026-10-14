package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractTargetEngines {
    private ContractTargetEngines() {}

    public static ContractTargetEngine defaultContractTargetEngine(Registry flags) {
        return new ContractTargetEngine(
                new ArrayList<>(List.of(
                        new PercentContractTargetAdjuster(2.1),
                        new TieredContractTargetAdjuster(
                                new ArrayList<>(List.of(58.0, 2389.0, 6838.0)),
                                new ArrayList<>(List.of(0.97, 0.85, 1.03))),
                        new RoundingContractTargetAdjuster(5.0),
                        new FlaggedContractTargetAdjuster(flags, "contract-target-rolling", 2.0),
                        new CapContractTargetAdjuster(24503.0),
                        new ContractTargetPriorityOffsetAdjuster(0.37))),
                new ArrayList<>(),
                0.1,
                57364.3);
    }
}
