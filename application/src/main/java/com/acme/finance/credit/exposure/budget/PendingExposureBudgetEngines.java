package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingExposureBudgetEngines {
    private PendingExposureBudgetEngines() {}

    public static PendingExposureBudgetEngine defaultPendingExposureBudgetEngine() {
        return new PendingExposureBudgetEngine(
                new ArrayList<>(List.of(
                        new TitlePendingExposureBudgetAdjuster(new HashMap<>(Map.of("south", 0.99, "west", 1.01))),
                        new PercentPendingExposureBudgetAdjuster(-12.7),
                        new MinimumPendingExposureBudgetAdjuster(47.4))),
                new ArrayList<>(),
                0.2,
                4180.5);
    }
}
