package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredAmortizationAuditEngines {
    private TieredAmortizationAuditEngines() {}

    public static TieredAmortizationAuditEngine defaultTieredAmortizationAuditEngine() {
        return new TieredAmortizationAuditEngine(
                new ArrayList<>(List.of(
                        new PercentTieredAmortizationAuditAdjuster(-18.0),
                        new TitleTieredAmortizationAuditAdjuster(new HashMap<>(Map.of("east", 1.28, "retail", 1.39))),
                        new TieredAmortizationAuditDiscountOffsetAdjuster(1.12))),
                new ArrayList<>(),
                0.1,
                32131.5);
    }
}
