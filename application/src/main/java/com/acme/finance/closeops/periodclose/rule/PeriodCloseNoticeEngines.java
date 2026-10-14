package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseNoticeEngines {
    private PeriodCloseNoticeEngines() {}

    public static PeriodCloseNoticeEngine defaultPeriodCloseNoticeEngine(Registry flags) {
        return new PeriodCloseNoticeEngine(
                new ArrayList<>(List.of(
                        new RoundingPeriodCloseNoticeAdjuster(5.0),
                        new PeriodCloseNoticeDurationMinutesOffsetAdjuster(1.0),
                        new CapPeriodCloseNoticeAdjuster(45026.0),
                        new TieredPeriodCloseNoticeAdjuster(
                                new ArrayList<>(List.of(924.0, 8288.0, 9632.0)),
                                new ArrayList<>(List.of(1.06, 1.08, 1.03))),
                        new FlaggedPeriodCloseNoticeAdjuster(flags, "period-close-notice-scheduled", -1.3))),
                new ArrayList<>(),
                1.7,
                97778.4);
    }
}
