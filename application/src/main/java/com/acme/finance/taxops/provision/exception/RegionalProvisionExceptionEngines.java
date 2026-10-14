package com.acme.finance.taxops.provision.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalProvisionExceptionEngines {
    private RegionalProvisionExceptionEngines() {}

    public static RegionalProvisionExceptionEngine defaultRegionalProvisionExceptionEngine(Registry flags) {
        return new RegionalProvisionExceptionEngine(
                new ArrayList<>(List.of(
                        new RegionalProvisionExceptionBudgetOffsetAdjuster(0.62),
                        new FlaggedRegionalProvisionExceptionAdjuster(flags, "regional-provision-exception-strict", -9.9),
                        new TieredRegionalProvisionExceptionAdjuster(
                                new ArrayList<>(List.of(100.0, 2149.0, 3210.0, 4987.0)),
                                new ArrayList<>(List.of(1.05, 1.19, 1.0, 0.88))),
                        new CapRegionalProvisionExceptionAdjuster(23603.0),
                        new MinimumRegionalProvisionExceptionAdjuster(5.7))),
                new ArrayList<>(),
                1.8,
                22767.0);
    }
}
