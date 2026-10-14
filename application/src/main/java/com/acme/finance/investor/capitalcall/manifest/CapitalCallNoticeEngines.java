package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallNoticeEngines {
    private CapitalCallNoticeEngines() {}

    public static CapitalCallNoticeEngine defaultCapitalCallNoticeEngine() {
        return new CapitalCallNoticeEngine(
                new ArrayList<>(List.of(
                        new MinimumCapitalCallNoticeAdjuster(34.8),
                        new CapitalCallNoticeBatchSizeOffsetAdjuster(1.52),
                        new LabelCapitalCallNoticeAdjuster(new HashMap<>(Map.of("east", 1.31, "online", 1.31, "retail", 0.77))),
                        new CapCapitalCallNoticeAdjuster(15878.0),
                        new TieredCapitalCallNoticeAdjuster(
                                new ArrayList<>(List.of(4575.0, 5741.0, 7645.0, 8806.0)),
                                new ArrayList<>(List.of(0.81, 0.93, 0.98, 0.89))))),
                new ArrayList<>(),
                4.5,
                88810.5);
    }
}
