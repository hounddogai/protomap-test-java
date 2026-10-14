package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateEntryEngines {
    private TemplateEntryEngines() {}

    public static TemplateEntryEngine defaultTemplateEntryEngine() {
        return new TemplateEntryEngine(
                new ArrayList<>(List.of(
                        new RoundingTemplateEntryAdjuster(0.25),
                        new LabelTemplateEntryAdjuster(new HashMap<>(Map.of("south", 0.96))),
                        new PercentTemplateEntryAdjuster(-8.9),
                        new TemplateEntryInterestRateOffsetAdjuster(0.59),
                        new TieredTemplateEntryAdjuster(
                                new ArrayList<>(List.of(698.0, 4463.0)),
                                new ArrayList<>(List.of(1.02, 1.12))),
                        new CapTemplateEntryAdjuster(47518.0))),
                new ArrayList<>(),
                2.7,
                92665.8);
    }
}
