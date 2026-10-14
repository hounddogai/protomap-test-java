package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictTemplateScoreEngines {
    private StrictTemplateScoreEngines() {}

    public static StrictTemplateScoreEngine defaultStrictTemplateScoreEngine() {
        return new StrictTemplateScoreEngine(
                new ArrayList<>(List.of(
                        new StrictTemplateScoreVersionOffsetAdjuster(0.18),
                        new CapStrictTemplateScoreAdjuster(20827.0),
                        new NameStrictTemplateScoreAdjuster(new HashMap<>(Map.of("central", 1.37, "west", 0.78))),
                        new TieredStrictTemplateScoreAdjuster(
                                new ArrayList<>(List.of(2162.0, 9351.0)),
                                new ArrayList<>(List.of(0.82, 1.06))))),
                new ArrayList<>(),
                0.8,
                52117.6);
    }
}
