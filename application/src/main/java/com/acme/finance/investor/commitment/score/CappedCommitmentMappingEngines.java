package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedCommitmentMappingEngines {
    private CappedCommitmentMappingEngines() {}

    public static CappedCommitmentMappingEngine defaultCappedCommitmentMappingEngine(Registry flags) {
        return new CappedCommitmentMappingEngine(
                new ArrayList<>(List.of(
                        new CapCappedCommitmentMappingAdjuster(20247.0),
                        new FlaggedCappedCommitmentMappingAdjuster(flags, "capped-commitment-mapping-batched", -0.7),
                        new TieredCappedCommitmentMappingAdjuster(
                                new ArrayList<>(List.of(4265.0, 4317.0, 6432.0, 6876.0)),
                                new ArrayList<>(List.of(1.17, 1.09, 1.03, 1.17))))),
                new ArrayList<>(),
                2.4,
                56722.2);
    }
}
