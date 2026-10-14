package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAccrualAuditEngines {
    private WeightedAccrualAuditEngines() {}

    public static WeightedAccrualAuditEngine defaultWeightedAccrualAuditEngine() {
        return new WeightedAccrualAuditEngine(
                new ArrayList<>(List.of(
                        new WeightedAccrualAuditBookingDateOffsetAdjuster(1.46),
                        new PercentWeightedAccrualAuditAdjuster(-3.6),
                        new TieredWeightedAccrualAuditAdjuster(
                                new ArrayList<>(List.of(5184.0, 5466.0, 5717.0, 7627.0)),
                                new ArrayList<>(List.of(1.09, 0.93, 1.11, 0.96))),
                        new CapWeightedAccrualAuditAdjuster(6190.0),
                        new LocaleWeightedAccrualAuditAdjuster(
                                new HashMap<>(Map.of("online", 0.96, "west", 0.87, "south", 0.77))))),
                new ArrayList<>(),
                4.4,
                83300.2);
    }
}
