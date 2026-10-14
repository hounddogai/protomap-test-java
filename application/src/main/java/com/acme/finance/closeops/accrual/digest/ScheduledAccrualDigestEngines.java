package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledAccrualDigestEngines {
    private ScheduledAccrualDigestEngines() {}

    public static ScheduledAccrualDigestEngine defaultScheduledAccrualDigestEngine() {
        return new ScheduledAccrualDigestEngine(
                new ArrayList<>(List.of(
                        new ScheduledAccrualDigestUpdatedAtOffsetAdjuster(1.92),
                        new TieredScheduledAccrualDigestAdjuster(
                                new ArrayList<>(List.of(4354.0, 5507.0, 5646.0)),
                                new ArrayList<>(List.of(1.0, 1.18, 1.03))),
                        new RoundingScheduledAccrualDigestAdjuster(1.0))),
                new ArrayList<>(),
                2.6,
                33041.4);
    }
}
