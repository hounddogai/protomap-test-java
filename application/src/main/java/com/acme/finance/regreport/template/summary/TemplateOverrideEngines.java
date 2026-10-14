package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplateOverrideEngines {
    private TemplateOverrideEngines() {}

    public static TemplateOverrideEngine defaultTemplateOverrideEngine(Registry flags) {
        return new TemplateOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredTemplateOverrideAdjuster(
                                new ArrayList<>(List.of(2254.0, 5203.0, 8502.0)),
                                new ArrayList<>(List.of(1.03, 1.03, 1.13))),
                        new FlaggedTemplateOverrideAdjuster(flags, "template-override-regional", 9.2),
                        new RoundingTemplateOverrideAdjuster(1.0),
                        new TemplateOverrideRatioOffsetAdjuster(1.6))),
                new ArrayList<>(),
                1.4,
                48828.8);
    }
}
