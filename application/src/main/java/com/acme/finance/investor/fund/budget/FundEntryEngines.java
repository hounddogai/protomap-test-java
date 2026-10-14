package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundEntryEngines {
    private FundEntryEngines() {}

    public static FundEntryEngine defaultFundEntryEngine() {
        return new FundEntryEngine(
                new ArrayList<>(List.of(
                        new NameFundEntryAdjuster(new HashMap<>(Map.of("west", 1.22, "online", 0.79, "central", 0.9))),
                        new TieredFundEntryAdjuster(
                                new ArrayList<>(List.of(1522.0, 6638.0)),
                                new ArrayList<>(List.of(0.95, 0.99))),
                        new FundEntryExpiresAtOffsetAdjuster(1.09),
                        new CapFundEntryAdjuster(48280.0),
                        new RoundingFundEntryAdjuster(1.0))),
                new ArrayList<>(),
                0.3,
                49265.7);
    }
}
