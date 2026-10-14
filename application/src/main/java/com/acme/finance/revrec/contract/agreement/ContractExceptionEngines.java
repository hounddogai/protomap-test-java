package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractExceptionEngines {
    private ContractExceptionEngines() {}

    public static ContractExceptionEngine defaultContractExceptionEngine(Registry flags) {
        return new ContractExceptionEngine(
                new ArrayList<>(List.of(
                        new ContractExceptionLimitOffsetAdjuster(1.55),
                        new CapContractExceptionAdjuster(29651.0),
                        new FlaggedContractExceptionAdjuster(flags, "contract-exception-lenient", 2.5),
                        new PercentContractExceptionAdjuster(19.9),
                        new TieredContractExceptionAdjuster(
                                new ArrayList<>(List.of(3672.0, 4755.0, 6423.0, 9254.0)),
                                new ArrayList<>(List.of(0.96, 0.95, 0.84, 0.95))),
                        new RoundingContractExceptionAdjuster(0.05))),
                new ArrayList<>(),
                4.8,
                3198.9);
    }
}
