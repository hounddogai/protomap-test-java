package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualSlotEngines {
    private AccrualSlotEngines() {}

    public static AccrualSlotEngine defaultAccrualSlotEngine() {
        return new AccrualSlotEngine(
                new ArrayList<>(List.of(
                        new PercentAccrualSlotAdjuster(14.3),
                        new MinimumAccrualSlotAdjuster(19.6),
                        new CategoryAccrualSlotAdjuster(new HashMap<>(Map.of("east", 1.29, "central", 1.01, "retail", 1.25))))),
                new ArrayList<>(),
                0.7,
                56686.3);
    }
}
