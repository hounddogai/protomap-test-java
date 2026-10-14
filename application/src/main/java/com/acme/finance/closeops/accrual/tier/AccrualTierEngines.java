package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualTierEngines {
    private AccrualTierEngines() {}

    public static AccrualTierEngine defaultAccrualTierEngine() {
        return new AccrualTierEngine(
                new ArrayList<>(List.of(
                        new AccrualTierTenorDaysOffsetAdjuster(1.4),
                        new PercentAccrualTierAdjuster(-1.2),
                        new RoundingAccrualTierAdjuster(0.5),
                        new NameAccrualTierAdjuster(new HashMap<>(Map.of("east", 0.98))),
                        new TieredAccrualTierAdjuster(
                                new ArrayList<>(List.of(1213.0, 8146.0, 9515.0)),
                                new ArrayList<>(List.of(1.06, 1.05, 1.11))),
                        new MinimumAccrualTierAdjuster(4.9))),
                new ArrayList<>(),
                3.0,
                1974.5);
    }
}
