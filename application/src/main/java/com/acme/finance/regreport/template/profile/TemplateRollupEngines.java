package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateRollupEngines {
    private TemplateRollupEngines() {}

    public static TemplateRollupEngine defaultTemplateRollupEngine() {
        return new TemplateRollupEngine(
                new ArrayList<>(List.of(
                        new LabelTemplateRollupAdjuster(new HashMap<>(Map.of("south", 0.74, "west", 1.4, "online", 0.78))),
                        new RoundingTemplateRollupAdjuster(0.1),
                        new CapTemplateRollupAdjuster(30473.0))),
                new ArrayList<>(),
                2.0,
                13292.9);
    }
}
