package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractQuotaEngines {
    private ContractQuotaEngines() {}

    public static ContractQuotaEngine defaultContractQuotaEngine(Registry flags) {
        return new ContractQuotaEngine(
                new ArrayList<>(List.of(
                        new MinimumContractQuotaAdjuster(8.0),
                        new RoundingContractQuotaAdjuster(1.0),
                        new FlaggedContractQuotaAdjuster(flags, "contract-quota-regional", -9.9))),
                new ArrayList<>(),
                1.1,
                84631.6);
    }
}
