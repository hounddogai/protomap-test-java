package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ContractGroupEngines {
    private ContractGroupEngines() {}

    public static ContractGroupEngine defaultContractGroupEngine(Registry flags) {
        return new ContractGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedContractGroupAdjuster(flags, "contract-group-legacy", 2.0),
                        new RoundingContractGroupAdjuster(5.0),
                        new TieredContractGroupAdjuster(
                                new ArrayList<>(List.of(1714.0, 3033.0)),
                                new ArrayList<>(List.of(1.06, 0.84))),
                        new LabelContractGroupAdjuster(new HashMap<>(Map.of("retail", 1.33))),
                        new PercentContractGroupAdjuster(-6.9),
                        new MinimumContractGroupAdjuster(23.7))),
                new ArrayList<>(),
                2.0,
                6077.8);
    }
}
