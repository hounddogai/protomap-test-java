package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalContractAllocationEngines {
    private SeasonalContractAllocationEngines() {}

    public static SeasonalContractAllocationEngine defaultSeasonalContractAllocationEngine(Registry flags) {
        return new SeasonalContractAllocationEngine(
                new ArrayList<>(List.of(
                        new PercentSeasonalContractAllocationAdjuster(-7.5),
                        new SeasonalContractAllocationApprovalLimitOffsetAdjuster(0.16),
                        new TieredSeasonalContractAllocationAdjuster(
                                new ArrayList<>(List.of(3150.0, 3477.0, 6103.0)),
                                new ArrayList<>(List.of(0.82, 0.84, 1.18))),
                        new FlaggedSeasonalContractAllocationAdjuster(flags, "seasonal-contract-allocation-tiered", 1.3))),
                new ArrayList<>(),
                2.0,
                89209.5);
    }
}
