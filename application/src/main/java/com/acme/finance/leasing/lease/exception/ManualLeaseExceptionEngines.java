package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualLeaseExceptionEngines {
    private ManualLeaseExceptionEngines() {}

    public static ManualLeaseExceptionEngine defaultManualLeaseExceptionEngine(Registry flags) {
        return new ManualLeaseExceptionEngine(
                new ArrayList<>(List.of(
                        new MinimumManualLeaseExceptionAdjuster(5.9),
                        new FlaggedManualLeaseExceptionAdjuster(flags, "manual-lease-exception-manual", 8.0),
                        new RoundingManualLeaseExceptionAdjuster(1.0),
                        new PercentManualLeaseExceptionAdjuster(-6.9))),
                new ArrayList<>(),
                0.2,
                20786.4);
    }
}
