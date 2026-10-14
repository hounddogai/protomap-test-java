package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallRollupEngines {
    private CapitalCallRollupEngines() {}

    public static CapitalCallRollupEngine defaultCapitalCallRollupEngine() {
        return new CapitalCallRollupEngine(
                new ArrayList<>(List.of(
                        new NameCapitalCallRollupAdjuster(new HashMap<>(Map.of("online", 0.87))),
                        new MinimumCapitalCallRollupAdjuster(35.1),
                        new PercentCapitalCallRollupAdjuster(-1.2))),
                new ArrayList<>(),
                3.2,
                59847.4);
    }
}
