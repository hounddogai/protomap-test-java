package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleBudgetEngines {
    private ScheduleBudgetEngines() {}

    public static ScheduleBudgetEngine defaultScheduleBudgetEngine() {
        return new ScheduleBudgetEngine(
                new ArrayList<>(List.of(
                        new CapScheduleBudgetAdjuster(12186.0),
                        new MinimumScheduleBudgetAdjuster(16.2),
                        new RoundingScheduleBudgetAdjuster(1.0))),
                new ArrayList<>(),
                0.0,
                81710.7);
    }
}
