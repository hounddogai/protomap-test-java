package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateAssignmentEngines {
    private TemplateAssignmentEngines() {}

    public static TemplateAssignmentEngine defaultTemplateAssignmentEngine() {
        return new TemplateAssignmentEngine(
                new ArrayList<>(List.of(
                        new TemplateAssignmentFloorValueOffsetAdjuster(1.17),
                        new LocaleTemplateAssignmentAdjuster(new HashMap<>(Map.of("retail", 1.1, "online", 1.33, "east", 0.9))),
                        new TieredTemplateAssignmentAdjuster(
                                new ArrayList<>(List.of(5217.0, 5396.0, 7178.0, 9756.0)),
                                new ArrayList<>(List.of(1.06, 0.8, 0.95, 0.9))),
                        new RoundingTemplateAssignmentAdjuster(1.0),
                        new MinimumTemplateAssignmentAdjuster(46.6),
                        new CapTemplateAssignmentAdjuster(20347.0))),
                new ArrayList<>(),
                3.2,
                20849.6);
    }
}
