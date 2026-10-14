package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryContractRequestEngines {
    private PrimaryContractRequestEngines() {}

    public static PrimaryContractRequestEngine defaultPrimaryContractRequestEngine(Registry flags) {
        return new PrimaryContractRequestEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryContractRequestAdjuster(
                                new ArrayList<>(List.of(1762.0, 2954.0, 8122.0, 8652.0)),
                                new ArrayList<>(List.of(1.1, 1.02, 0.9, 0.84))),
                        new PercentPrimaryContractRequestAdjuster(0.0),
                        new FlaggedPrimaryContractRequestAdjuster(flags, "primary-contract-request-manual", 8.0),
                        new CapPrimaryContractRequestAdjuster(37039.0))),
                new ArrayList<>(),
                0.3,
                72689.8);
    }
}
