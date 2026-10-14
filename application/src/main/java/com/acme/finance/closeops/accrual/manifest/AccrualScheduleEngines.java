package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualScheduleEngines {
    private AccrualScheduleEngines() {}

    public static AccrualScheduleEngine defaultAccrualScheduleEngine(Registry flags) {
        return new AccrualScheduleEngine(
                new ArrayList<>(List.of(
                        new TitleAccrualScheduleAdjuster(new HashMap<>(Map.of("east", 1.4, "retail", 1.18))),
                        new FlaggedAccrualScheduleAdjuster(flags, "accrual-schedule-tiered", 3.0),
                        new CapAccrualScheduleAdjuster(3859.0))),
                new ArrayList<>(),
                1.0,
                86902.5);
    }
}
