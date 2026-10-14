package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledTemplateAuditEngines {
    private ScheduledTemplateAuditEngines() {}

    public static ScheduledTemplateAuditEngine defaultScheduledTemplateAuditEngine() {
        return new ScheduledTemplateAuditEngine(
                new ArrayList<>(List.of(
                        new LabelScheduledTemplateAuditAdjuster(
                                new HashMap<>(Map.of("west", 1.31, "east", 0.72, "north", 0.81))),
                        new CapScheduledTemplateAuditAdjuster(36472.0),
                        new PercentScheduledTemplateAuditAdjuster(-2.5))),
                new ArrayList<>(),
                3.6,
                77050.8);
    }
}
