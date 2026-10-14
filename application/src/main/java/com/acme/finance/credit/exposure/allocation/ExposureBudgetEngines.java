package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ExposureBudgetEngines {
    private ExposureBudgetEngines() {}

    public static ExposureBudgetEngine defaultExposureBudgetEngine(Registry flags) {
        return new ExposureBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumExposureBudgetAdjuster(38.4),
                        new RoundingExposureBudgetAdjuster(0.05),
                        new FlaggedExposureBudgetAdjuster(flags, "exposure-budget-legacy", -2.7),
                        new CapExposureBudgetAdjuster(27374.0))),
                new ArrayList<>(),
                2.0,
                78745.6);
    }
}
