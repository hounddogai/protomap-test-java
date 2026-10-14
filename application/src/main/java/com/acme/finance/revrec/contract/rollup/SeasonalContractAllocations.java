package com.acme.finance.revrec.contract.rollup;

import java.util.HashMap;

public final class SeasonalContractAllocations {
    private SeasonalContractAllocations() {}

    /** Starts a seasonal contract allocation in status open. */
    public static SeasonalContractAllocation newSeasonalContractAllocation(String code, String label) {
        return new SeasonalContractAllocation(
                code,
                label,
                0,
                0,
                "",
                new HashMap<>(),
                0.0,
                0.0,
                "",
                SeasonalContractAllocationStatus.OPEN);
    }
}
