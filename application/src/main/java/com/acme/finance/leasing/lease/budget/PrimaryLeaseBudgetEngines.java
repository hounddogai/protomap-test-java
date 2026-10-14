package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryLeaseBudgetEngines {
    private PrimaryLeaseBudgetEngines() {}

    public static PrimaryLeaseBudgetEngine defaultPrimaryLeaseBudgetEngine(Registry flags) {
        return new PrimaryLeaseBudgetEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryLeaseBudgetAdjuster(0.1),
                        new CapPrimaryLeaseBudgetAdjuster(3369.0),
                        new MinimumPrimaryLeaseBudgetAdjuster(26.1),
                        new FlaggedPrimaryLeaseBudgetAdjuster(flags, "primary-lease-budget-rolling", 7.1))),
                new ArrayList<>(),
                0.4,
                4227.0);
    }
}
