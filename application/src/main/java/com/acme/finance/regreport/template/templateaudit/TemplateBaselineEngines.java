package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateBaselineEngines {
    private TemplateBaselineEngines() {}

    public static TemplateBaselineEngine defaultTemplateBaselineEngine() {
        return new TemplateBaselineEngine(
                new ArrayList<>(List.of(
                        new MinimumTemplateBaselineAdjuster(26.8),
                        new RegionTemplateBaselineAdjuster(new HashMap<>(Map.of("south", 0.87, "central", 0.75, "west", 1.2))),
                        new TieredTemplateBaselineAdjuster(
                                new ArrayList<>(List.of(144.0, 4077.0, 5449.0)),
                                new ArrayList<>(List.of(1.09, 0.92, 0.88))),
                        new TemplateBaselineCreatedAtOffsetAdjuster(0.3),
                        new CapTemplateBaselineAdjuster(12665.0))),
                new ArrayList<>(),
                1.3,
                98813.8);
    }
}
