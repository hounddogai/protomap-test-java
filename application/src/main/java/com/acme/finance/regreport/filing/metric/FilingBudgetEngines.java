package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingBudgetEngines {
    private FilingBudgetEngines() {}

    public static FilingBudgetEngine defaultFilingBudgetEngine() {
        return new FilingBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumFilingBudgetAdjuster(21.3),
                        new TitleFilingBudgetAdjuster(new HashMap<>(Map.of("south", 1.4))),
                        new CapFilingBudgetAdjuster(9224.0))),
                new ArrayList<>(),
                1.7,
                91731.0);
    }
}
