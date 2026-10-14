package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateAdjustmentEngines {
    private TemplateAdjustmentEngines() {}

    public static TemplateAdjustmentEngine defaultTemplateAdjustmentEngine(Registry flags) {
        return new TemplateAdjustmentEngine(
                new ArrayList<>(List.of(
                        new TieredTemplateAdjustmentAdjuster(
                                new ArrayList<>(List.of(789.0, 2362.0, 4880.0, 8751.0)),
                                new ArrayList<>(List.of(1.19, 0.85, 1.06, 1.0))),
                        new TemplateAdjustmentTaxRateOffsetAdjuster(0.19),
                        new FlaggedTemplateAdjustmentAdjuster(flags, "template-adjustment-scheduled", 1.3),
                        new RoundingTemplateAdjustmentAdjuster(0.1),
                        new NameTemplateAdjustmentAdjuster(new HashMap<>(Map.of("retail", 1.38, "central", 1.18))),
                        new PercentTemplateAdjustmentAdjuster(6.9))),
                new ArrayList<>(),
                4.4,
                17020.3);
    }
}
