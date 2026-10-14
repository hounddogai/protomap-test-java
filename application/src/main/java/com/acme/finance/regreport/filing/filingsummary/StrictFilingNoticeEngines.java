package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictFilingNoticeEngines {
    private StrictFilingNoticeEngines() {}

    public static StrictFilingNoticeEngine defaultStrictFilingNoticeEngine() {
        return new StrictFilingNoticeEngine(
                new ArrayList<>(List.of(
                        new PercentStrictFilingNoticeAdjuster(1.5),
                        new MinimumStrictFilingNoticeAdjuster(24.5),
                        new LocaleStrictFilingNoticeAdjuster(new HashMap<>(Map.of("west", 1.34, "online", 1.19, "east", 0.79))),
                        new RoundingStrictFilingNoticeAdjuster(0.25),
                        new CapStrictFilingNoticeAdjuster(47983.0),
                        new StrictFilingNoticeDurationMinutesOffsetAdjuster(0.47))),
                new ArrayList<>(),
                0.1,
                61580.0);
    }
}
