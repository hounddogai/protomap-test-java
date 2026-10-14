package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualContractAllocationEngines {
    private ManualContractAllocationEngines() {}

    public static ManualContractAllocationEngine defaultManualContractAllocationEngine(Registry flags) {
        return new ManualContractAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredManualContractAllocationAdjuster(
                                new ArrayList<>(List.of(3550.0, 9531.0)),
                                new ArrayList<>(List.of(0.85, 1.07))),
                        new FlaggedManualContractAllocationAdjuster(flags, "manual-contract-allocation-pending", 1.9),
                        new RoundingManualContractAllocationAdjuster(0.1),
                        new MinimumManualContractAllocationAdjuster(37.3))),
                new ArrayList<>(),
                1.0,
                56198.9);
    }
}
