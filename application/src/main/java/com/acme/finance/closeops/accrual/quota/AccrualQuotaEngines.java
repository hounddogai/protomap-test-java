package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public final class AccrualQuotaEngines {
    private AccrualQuotaEngines() {}

    public static AccrualQuotaEngine defaultAccrualQuotaEngine() {
        return new AccrualQuotaEngine(
                new ArrayList<>(List.of(
                        new RoundingAccrualQuotaAdjuster(0.25),
                        new PercentAccrualQuotaAdjuster(4.2),
                        new CapAccrualQuotaAdjuster(8266.0),
                        new AccrualQuotaRetriesOffsetAdjuster(0.23))),
                new ArrayList<>(),
                1.0,
                11964.9);
    }
}
