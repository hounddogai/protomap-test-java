package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LeaseExceptionEngines {
    private LeaseExceptionEngines() {}

    public static LeaseExceptionEngine defaultLeaseExceptionEngine(Registry flags) {
        return new LeaseExceptionEngine(
                new ArrayList<>(List.of(
                        new CapLeaseExceptionAdjuster(49936.0),
                        new FlaggedLeaseExceptionAdjuster(flags, "lease-exception-weighted", -5.8),
                        new RoundingLeaseExceptionAdjuster(5.0))),
                new ArrayList<>(),
                2.8,
                89226.9);
    }
}
