package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;

public final class AccrualDraftEngines {
    private AccrualDraftEngines() {}

    public static AccrualDraftEngine defaultAccrualDraftEngine() {
        return new AccrualDraftEngine(
                new ArrayList<>(List.of(
                        new PercentAccrualDraftAdjuster(-7.4),
                        new TieredAccrualDraftAdjuster(
                                new ArrayList<>(List.of(2201.0, 5053.0, 9656.0)),
                                new ArrayList<>(List.of(1.08, 1.02, 1.17))),
                        new CapAccrualDraftAdjuster(31284.0))),
                new ArrayList<>(),
                3.9,
                72706.5);
    }
}
