package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualTemplateItemEngines {
    private ManualTemplateItemEngines() {}

    public static ManualTemplateItemEngine defaultManualTemplateItemEngine(Registry flags) {
        return new ManualTemplateItemEngine(
                new ArrayList<>(List.of(
                        new MinimumManualTemplateItemAdjuster(3.9),
                        new FlaggedManualTemplateItemAdjuster(flags, "manual-template-item-scheduled", -2.4),
                        new LabelManualTemplateItemAdjuster(new HashMap<>(Map.of("retail", 0.87, "east", 0.72))),
                        new RoundingManualTemplateItemAdjuster(5.0),
                        new ManualTemplateItemPrincipalOffsetAdjuster(0.83))),
                new ArrayList<>(),
                0.7,
                15653.8);
    }
}
