package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateThresholdEngines {
    private TemplateThresholdEngines() {}

    public static TemplateThresholdEngine defaultTemplateThresholdEngine(Registry flags) {
        return new TemplateThresholdEngine(
                new ArrayList<>(List.of(
                        new NameTemplateThresholdAdjuster(new HashMap<>(Map.of("north", 1.26))),
                        new FlaggedTemplateThresholdAdjuster(flags, "template-threshold-batched", -0.0),
                        new TemplateThresholdMarginOffsetAdjuster(1.45),
                        new TieredTemplateThresholdAdjuster(
                                new ArrayList<>(List.of(2105.0, 4702.0, 4825.0, 4856.0)),
                                new ArrayList<>(List.of(0.91, 1.12, 1.04, 1.16))),
                        new PercentTemplateThresholdAdjuster(-2.0))),
                new ArrayList<>(),
                2.5,
                49173.9);
    }
}
