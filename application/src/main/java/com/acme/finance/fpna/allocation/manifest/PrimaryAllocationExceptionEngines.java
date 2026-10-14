package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryAllocationExceptionEngines {
    private PrimaryAllocationExceptionEngines() {}

    public static PrimaryAllocationExceptionEngine defaultPrimaryAllocationExceptionEngine(Registry flags) {
        return new PrimaryAllocationExceptionEngine(
                new ArrayList<>(List.of(
                        new PrimaryAllocationExceptionCreatedAtOffsetAdjuster(0.08),
                        new PercentPrimaryAllocationExceptionAdjuster(1.2),
                        new FlaggedPrimaryAllocationExceptionAdjuster(flags, "primary-allocation-exception-regional", -4.6))),
                new ArrayList<>(),
                1.5,
                83608.3);
    }
}
