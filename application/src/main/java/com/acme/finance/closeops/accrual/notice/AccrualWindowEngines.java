package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public final class AccrualWindowEngines {
    private AccrualWindowEngines() {}

    public static AccrualWindowEngine defaultAccrualWindowEngine() {
        return new AccrualWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumAccrualWindowAdjuster(38.6),
                        new TieredAccrualWindowAdjuster(
                                new ArrayList<>(List.of(4918.0, 6168.0, 9454.0)),
                                new ArrayList<>(List.of(1.14, 1.01, 0.89))),
                        new CapAccrualWindowAdjuster(14902.0),
                        new RoundingAccrualWindowAdjuster(5.0),
                        new AccrualWindowAttemptsOffsetAdjuster(0.42))),
                new ArrayList<>(),
                0.4,
                67946.0);
    }
}
