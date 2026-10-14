package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitNoticeEngines {
    private SpendLimitNoticeEngines() {}

    public static SpendLimitNoticeEngine defaultSpendLimitNoticeEngine() {
        return new SpendLimitNoticeEngine(
                new ArrayList<>(List.of(
                        new TieredSpendLimitNoticeAdjuster(
                                new ArrayList<>(List.of(2815.0, 4940.0, 8729.0, 8929.0)),
                                new ArrayList<>(List.of(1.0, 0.86, 1.09, 0.97))),
                        new PercentSpendLimitNoticeAdjuster(-5.0),
                        new MinimumSpendLimitNoticeAdjuster(35.3))),
                new ArrayList<>(),
                4.0,
                98689.5);
    }
}
