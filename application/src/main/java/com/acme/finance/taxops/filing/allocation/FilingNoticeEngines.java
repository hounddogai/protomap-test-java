package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingNoticeEngines {
    private FilingNoticeEngines() {}

    public static FilingNoticeEngine defaultFilingNoticeEngine() {
        return new FilingNoticeEngine(
                new ArrayList<>(List.of(
                        new TieredFilingNoticeAdjuster(
                                new ArrayList<>(List.of(1282.0, 3866.0, 6779.0, 6876.0)),
                                new ArrayList<>(List.of(0.94, 1.17, 0.81, 0.94))),
                        new ChannelFilingNoticeAdjuster(new HashMap<>(Map.of("east", 0.97, "online", 0.85))),
                        new FilingNoticeStartsAtOffsetAdjuster(1.84),
                        new RoundingFilingNoticeAdjuster(0.5),
                        new MinimumFilingNoticeAdjuster(20.0))),
                new ArrayList<>(),
                2.7,
                68851.6);
    }
}
