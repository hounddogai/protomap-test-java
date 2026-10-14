package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledSweepTemplateEngines {
    private ScheduledSweepTemplateEngines() {}

    public static ScheduledSweepTemplateEngine defaultScheduledSweepTemplateEngine() {
        return new ScheduledSweepTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduledSweepTemplateAdjuster(35.6),
                        new TieredScheduledSweepTemplateAdjuster(
                                new ArrayList<>(List.of(2189.0, 2326.0, 3376.0)),
                                new ArrayList<>(List.of(0.8, 0.84, 1.04))),
                        new CapScheduledSweepTemplateAdjuster(28417.0))),
                new ArrayList<>(),
                4.5,
                48223.1);
    }
}
