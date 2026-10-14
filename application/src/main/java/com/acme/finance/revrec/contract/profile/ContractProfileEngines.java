package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractProfileEngines {
    private ContractProfileEngines() {}

    public static ContractProfileEngine defaultContractProfileEngine(Registry flags) {
        return new ContractProfileEngine(
                new ArrayList<>(List.of(
                        new ContractProfileRateOffsetAdjuster(1.95),
                        new FlaggedContractProfileAdjuster(flags, "contract-profile-fallback", 3.0),
                        new CapContractProfileAdjuster(18676.0))),
                new ArrayList<>(),
                2.7,
                27998.5);
    }
}
