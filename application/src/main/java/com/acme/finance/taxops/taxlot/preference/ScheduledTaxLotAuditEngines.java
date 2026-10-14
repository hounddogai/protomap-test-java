package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledTaxLotAuditEngines {
    private ScheduledTaxLotAuditEngines() {}

    public static ScheduledTaxLotAuditEngine defaultScheduledTaxLotAuditEngine() {
        return new ScheduledTaxLotAuditEngine(
                new ArrayList<>(List.of(
                        new PercentScheduledTaxLotAuditAdjuster(21.0),
                        new TieredScheduledTaxLotAuditAdjuster(
                                new ArrayList<>(List.of(6905.0, 7757.0, 9692.0)),
                                new ArrayList<>(List.of(1.11, 0.89, 1.04))),
                        new CapScheduledTaxLotAuditAdjuster(28182.0),
                        new RoundingScheduledTaxLotAuditAdjuster(0.05),
                        new TitleScheduledTaxLotAuditAdjuster(new HashMap<>(Map.of("east", 0.72, "south", 0.9))))),
                new ArrayList<>(),
                2.7,
                91511.7);
    }
}
