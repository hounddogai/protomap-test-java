package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractAllocationEngines {
    private ContractAllocationEngines() {}

    public static ContractAllocationEngine defaultContractAllocationEngine(Registry flags) {
        return new ContractAllocationEngine(
                new ArrayList<>(List.of(
                        new RoundingContractAllocationAdjuster(5.0),
                        new CapContractAllocationAdjuster(9879.0),
                        new PercentContractAllocationAdjuster(-13.8),
                        new FlaggedContractAllocationAdjuster(flags, "contract-allocation-strict", -8.1),
                        new ContractAllocationUpdatedAtOffsetAdjuster(1.67),
                        new MinimumContractAllocationAdjuster(19.8))),
                new ArrayList<>(),
                0.6,
                24192.4);
    }
}
