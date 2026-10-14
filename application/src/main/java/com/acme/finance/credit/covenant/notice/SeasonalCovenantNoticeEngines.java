package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalCovenantNoticeEngines {
    private SeasonalCovenantNoticeEngines() {}

    public static SeasonalCovenantNoticeEngine defaultSeasonalCovenantNoticeEngine() {
        return new SeasonalCovenantNoticeEngine(
                new ArrayList<>(List.of(
                        new NameSeasonalCovenantNoticeAdjuster(new HashMap<>(Map.of("south", 1.22))),
                        new MinimumSeasonalCovenantNoticeAdjuster(26.0),
                        new TieredSeasonalCovenantNoticeAdjuster(
                                new ArrayList<>(List.of(4650.0, 9199.0)),
                                new ArrayList<>(List.of(1.12, 1.13))),
                        new RoundingSeasonalCovenantNoticeAdjuster(5.0),
                        new CapSeasonalCovenantNoticeAdjuster(3695.0),
                        new SeasonalCovenantNoticeBookingDateOffsetAdjuster(1.19))),
                new ArrayList<>(),
                0.9,
                88615.6);
    }
}
