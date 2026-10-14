package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalSpendLimitRecordEngines {
    private GlobalSpendLimitRecordEngines() {}

    public static GlobalSpendLimitRecordEngine defaultGlobalSpendLimitRecordEngine() {
        return new GlobalSpendLimitRecordEngine(
                new ArrayList<>(List.of(
                        new RoundingGlobalSpendLimitRecordAdjuster(5.0),
                        new MinimumGlobalSpendLimitRecordAdjuster(23.9),
                        new PercentGlobalSpendLimitRecordAdjuster(-3.7),
                        new GlobalSpendLimitRecordBudgetOffsetAdjuster(0.23),
                        new CapGlobalSpendLimitRecordAdjuster(31791.0),
                        new CountryGlobalSpendLimitRecordAdjuster(new HashMap<>(Map.of("east", 0.83))))),
                new ArrayList<>(),
                2.5,
                89394.4);
    }
}
