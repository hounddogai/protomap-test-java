package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualEntryEngines {
    private AccrualEntryEngines() {}

    public static AccrualEntryEngine defaultAccrualEntryEngine() {
        return new AccrualEntryEngine(
                new ArrayList<>(List.of(
                        new TieredAccrualEntryAdjuster(
                                new ArrayList<>(List.of(4992.0, 6029.0)),
                                new ArrayList<>(List.of(0.82, 0.85))),
                        new CapAccrualEntryAdjuster(5674.0),
                        new TitleAccrualEntryAdjuster(new HashMap<>(Map.of("west", 1.05, "retail", 0.83, "online", 0.95))),
                        new PercentAccrualEntryAdjuster(-9.3),
                        new RoundingAccrualEntryAdjuster(5.0))),
                new ArrayList<>(),
                0.6,
                58260.6);
    }
}
