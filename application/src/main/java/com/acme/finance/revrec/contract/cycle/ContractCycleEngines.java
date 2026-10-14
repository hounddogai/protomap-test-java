package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ContractCycleEngines {
    private ContractCycleEngines() {}

    public static ContractCycleEngine defaultContractCycleEngine(Registry flags) {
        return new ContractCycleEngine(
                new ArrayList<>(List.of(
                        new CapContractCycleAdjuster(27625.0),
                        new RoundingContractCycleAdjuster(5.0),
                        new PercentContractCycleAdjuster(-12.8),
                        new LabelContractCycleAdjuster(new HashMap<>(Map.of("north", 1.17, "online", 1.18, "retail", 0.88))),
                        new MinimumContractCycleAdjuster(11.5),
                        new FlaggedContractCycleAdjuster(flags, "contract-cycle-tiered", -8.1))),
                new ArrayList<>(),
                1.1,
                16076.1);
    }
}
