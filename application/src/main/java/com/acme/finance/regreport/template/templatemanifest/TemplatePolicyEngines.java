package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplatePolicyEngines {
    private TemplatePolicyEngines() {}

    public static TemplatePolicyEngine defaultTemplatePolicyEngine() {
        return new TemplatePolicyEngine(
                new ArrayList<>(List.of(
                        new TieredTemplatePolicyAdjuster(
                                new ArrayList<>(List.of(765.0, 3360.0, 5314.0, 8566.0)),
                                new ArrayList<>(List.of(0.92, 1.06, 0.83, 0.85))),
                        new SourceTemplatePolicyAdjuster(new HashMap<>(Map.of("east", 1.14))),
                        new MinimumTemplatePolicyAdjuster(30.6))),
                new ArrayList<>(),
                2.0,
                61742.0);
    }
}
