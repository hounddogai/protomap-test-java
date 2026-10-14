package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateSlotEngines {
    private TemplateSlotEngines() {}

    public static TemplateSlotEngine defaultTemplateSlotEngine(Registry flags) {
        return new TemplateSlotEngine(
                new ArrayList<>(List.of(
                        new TemplateSlotUpdatedAtOffsetAdjuster(0.07),
                        new TitleTemplateSlotAdjuster(new HashMap<>(Map.of("retail", 1.02, "central", 1.1, "east", 1.05))),
                        new FlaggedTemplateSlotAdjuster(flags, "template-slot-weighted", -4.0),
                        new TieredTemplateSlotAdjuster(
                                new ArrayList<>(List.of(168.0, 2570.0, 3500.0, 4895.0)),
                                new ArrayList<>(List.of(1.14, 1.03, 0.94, 1.08))),
                        new CapTemplateSlotAdjuster(6417.0),
                        new MinimumTemplateSlotAdjuster(28.3))),
                new ArrayList<>(),
                0.8,
                7127.9);
    }
}
