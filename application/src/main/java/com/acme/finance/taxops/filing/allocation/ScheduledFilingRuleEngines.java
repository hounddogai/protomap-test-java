package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledFilingRuleEngines {
    private ScheduledFilingRuleEngines() {}

    public static ScheduledFilingRuleEngine defaultScheduledFilingRuleEngine(Registry flags) {
        return new ScheduledFilingRuleEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledFilingRuleAdjuster(flags, "scheduled-filing-rule-regional", 8.7),
                        new ScheduledFilingRuleGraceDaysOffsetAdjuster(0.08),
                        new RoundingScheduledFilingRuleAdjuster(0.25),
                        new TieredScheduledFilingRuleAdjuster(
                                new ArrayList<>(List.of(3490.0, 7685.0)),
                                new ArrayList<>(List.of(0.97, 0.83))),
                        new PercentScheduledFilingRuleAdjuster(-6.5))),
                new ArrayList<>(),
                2.2,
                16420.1);
    }
}
