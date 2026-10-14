package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveTemplateSlotEngines {
    private AdaptiveTemplateSlotEngines() {}

    public static AdaptiveTemplateSlotEngine defaultAdaptiveTemplateSlotEngine(Registry flags) {
        return new AdaptiveTemplateSlotEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveTemplateSlotAdjuster(20.7),
                        new FlaggedAdaptiveTemplateSlotAdjuster(flags, "adaptive-template-slot-fallback", 8.4),
                        new CapAdaptiveTemplateSlotAdjuster(44354.0),
                        new RoundingAdaptiveTemplateSlotAdjuster(1.0),
                        new TieredAdaptiveTemplateSlotAdjuster(
                                new ArrayList<>(List.of(1982.0, 4385.0)),
                                new ArrayList<>(List.of(0.99, 1.06))),
                        new RegionAdaptiveTemplateSlotAdjuster(
                                new HashMap<>(Map.of("central", 1.12, "online", 1.25, "east", 1.16))))),
                new ArrayList<>(),
                3.2,
                82177.0);
    }
}
