package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultContractRequestEngines {
    private DefaultContractRequestEngines() {}

    public static DefaultContractRequestEngine defaultDefaultContractRequestEngine(Registry flags) {
        return new DefaultContractRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultContractRequestAdjuster(0.5),
                        new DefaultContractRequestMaximumOffsetAdjuster(1.46),
                        new CapDefaultContractRequestAdjuster(47930.0),
                        new FlaggedDefaultContractRequestAdjuster(flags, "default-contract-request-strict", -2.6))),
                new ArrayList<>(),
                0.2,
                2199.0);
    }
}
