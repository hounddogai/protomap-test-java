package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractVarianceEngines {
    private ContractVarianceEngines() {}

    public static ContractVarianceEngine defaultContractVarianceEngine(Registry flags) {
        return new ContractVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredContractVarianceAdjuster(
                                new ArrayList<>(List.of(5422.0, 6523.0, 7722.0)),
                                new ArrayList<>(List.of(1.04, 0.98, 1.04))),
                        new FlaggedContractVarianceAdjuster(flags, "contract-variance-seasonal", 9.7),
                        new ContractVarianceLimitOffsetAdjuster(1.35))),
                new ArrayList<>(),
                0.8,
                70985.6);
    }
}
