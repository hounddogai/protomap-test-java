package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public final class TemplateScheduleEngines {
    private TemplateScheduleEngines() {}

    public static TemplateScheduleEngine defaultTemplateScheduleEngine() {
        return new TemplateScheduleEngine(
                new ArrayList<>(List.of(
                        new TemplateScheduleBudgetOffsetAdjuster(0.59),
                        new PercentTemplateScheduleAdjuster(-13.4),
                        new TieredTemplateScheduleAdjuster(
                                new ArrayList<>(List.of(399.0, 3281.0)),
                                new ArrayList<>(List.of(0.98, 0.95))),
                        new RoundingTemplateScheduleAdjuster(1.0))),
                new ArrayList<>(),
                1.3,
                64425.4);
    }
}
