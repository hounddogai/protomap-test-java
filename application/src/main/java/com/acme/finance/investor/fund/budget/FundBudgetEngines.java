package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundBudgetEngines {
    private FundBudgetEngines() {}

    public static FundBudgetEngine defaultFundBudgetEngine() {
        return new FundBudgetEngine(
                new ArrayList<>(List.of(
                        new PercentFundBudgetAdjuster(15.3),
                        new MinimumFundBudgetAdjuster(22.7),
                        new CountryFundBudgetAdjuster(new HashMap<>(Map.of("east", 0.82, "online", 1.35))),
                        new FundBudgetValueDateOffsetAdjuster(0.58))),
                new ArrayList<>(),
                4.4,
                73623.4);
    }
}
