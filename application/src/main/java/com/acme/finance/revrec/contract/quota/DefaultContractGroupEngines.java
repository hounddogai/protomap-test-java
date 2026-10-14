package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultContractGroupEngines {
    private DefaultContractGroupEngines() {}

    public static DefaultContractGroupEngine defaultDefaultContractGroupEngine(Registry flags) {
        return new DefaultContractGroupEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultContractGroupAdjuster(
                                new ArrayList<>(List.of(2450.0, 7650.0)),
                                new ArrayList<>(List.of(1.15, 1.2))),
                        new FlaggedDefaultContractGroupAdjuster(flags, "default-contract-group-manual", -3.3),
                        new DefaultContractGroupRatioOffsetAdjuster(0.74),
                        new RoundingDefaultContractGroupAdjuster(0.25))),
                new ArrayList<>(),
                1.1,
                99303.4);
    }
}
