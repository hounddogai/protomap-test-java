package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalFundRecordEngines {
    private SeasonalFundRecordEngines() {}

    public static SeasonalFundRecordEngine defaultSeasonalFundRecordEngine(Registry flags) {
        return new SeasonalFundRecordEngine(
                new ArrayList<>(List.of(
                        new PercentSeasonalFundRecordAdjuster(24.9),
                        new CapSeasonalFundRecordAdjuster(35251.0),
                        new TieredSeasonalFundRecordAdjuster(
                                new ArrayList<>(List.of(3390.0, 8884.0)),
                                new ArrayList<>(List.of(1.02, 0.89))),
                        new FlaggedSeasonalFundRecordAdjuster(flags, "seasonal-fund-record-regional", 5.5),
                        new TitleSeasonalFundRecordAdjuster(new HashMap<>(Map.of("online", 0.8, "south", 1.28))))),
                new ArrayList<>(),
                3.9,
                67693.4);
    }
}
