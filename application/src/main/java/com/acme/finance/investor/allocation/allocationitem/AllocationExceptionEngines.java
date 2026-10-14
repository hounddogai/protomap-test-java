package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationExceptionEngines {
    private AllocationExceptionEngines() {}

    public static AllocationExceptionEngine defaultAllocationExceptionEngine(Registry flags) {
        return new AllocationExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationExceptionAdjuster(flags, "allocation-exception-capped", 6.5),
                        new MinimumAllocationExceptionAdjuster(25.2),
                        new CountryAllocationExceptionAdjuster(new HashMap<>(Map.of("north", 1.36))))),
                new ArrayList<>(),
                3.3,
                13796.7);
    }
}
