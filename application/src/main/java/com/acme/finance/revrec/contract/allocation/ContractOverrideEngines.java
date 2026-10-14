package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractOverrideEngines {
    private ContractOverrideEngines() {}

    public static ContractOverrideEngine defaultContractOverrideEngine(Registry flags) {
        return new ContractOverrideEngine(
                new ArrayList<>(List.of(
                        new RoundingContractOverrideAdjuster(0.05),
                        new FlaggedContractOverrideAdjuster(flags, "contract-override-strict", 3.9),
                        new MinimumContractOverrideAdjuster(14.1),
                        new PercentContractOverrideAdjuster(-2.7),
                        new CapContractOverrideAdjuster(39506.0))),
                new ArrayList<>(),
                3.1,
                18379.1);
    }
}
