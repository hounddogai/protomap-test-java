package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualNoticeEngines {
    private AccrualNoticeEngines() {}

    public static AccrualNoticeEngine defaultAccrualNoticeEngine() {
        return new AccrualNoticeEngine(
                new ArrayList<>(List.of(
                        new SourceAccrualNoticeAdjuster(new HashMap<>(Map.of("online", 0.96, "central", 1.29))),
                        new AccrualNoticeVersionOffsetAdjuster(1.14),
                        new CapAccrualNoticeAdjuster(47035.0),
                        new PercentAccrualNoticeAdjuster(20.0),
                        new RoundingAccrualNoticeAdjuster(0.1))),
                new ArrayList<>(),
                2.1,
                4087.7);
    }
}
