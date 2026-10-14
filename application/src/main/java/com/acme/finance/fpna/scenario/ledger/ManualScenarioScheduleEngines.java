package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualScenarioScheduleEngines {
    private ManualScenarioScheduleEngines() {}

    public static ManualScenarioScheduleEngine defaultManualScenarioScheduleEngine(Registry flags) {
        return new ManualScenarioScheduleEngine(
                new ArrayList<>(List.of(
                        new TieredManualScenarioScheduleAdjuster(
                                new ArrayList<>(List.of(186.0, 8402.0)),
                                new ArrayList<>(List.of(0.88, 0.91))),
                        new FlaggedManualScenarioScheduleAdjuster(flags, "manual-scenario-schedule-weighted", 7.3),
                        new MinimumManualScenarioScheduleAdjuster(10.0),
                        new PercentManualScenarioScheduleAdjuster(24.9),
                        new CapManualScenarioScheduleAdjuster(48767.0))),
                new ArrayList<>(),
                4.5,
                51301.8);
    }
}
