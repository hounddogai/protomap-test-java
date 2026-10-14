package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualScheduleRuleEngines {
    private ManualScheduleRuleEngines() {}

    public static ManualScheduleRuleEngine defaultManualScheduleRuleEngine(Registry flags) {
        return new ManualScheduleRuleEngine(
                new ArrayList<>(List.of(
                        new ManualScheduleRuleTenorDaysOffsetAdjuster(0.6),
                        new FlaggedManualScheduleRuleAdjuster(flags, "manual-schedule-rule-manual", -4.0),
                        new UnitManualScheduleRuleAdjuster(new HashMap<>(Map.of("north", 0.77, "retail", 1.03))))),
                new ArrayList<>(),
                2.3,
                9560.1);
    }
}
