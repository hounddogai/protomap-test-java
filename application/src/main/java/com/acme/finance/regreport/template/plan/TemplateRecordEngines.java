package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplateRecordEngines {
    private TemplateRecordEngines() {}

    public static TemplateRecordEngine defaultTemplateRecordEngine(Registry flags) {
        return new TemplateRecordEngine(
                new ArrayList<>(List.of(
                        new TieredTemplateRecordAdjuster(
                                new ArrayList<>(List.of(3620.0, 4899.0, 6316.0, 8130.0)),
                                new ArrayList<>(List.of(1.04, 0.84, 1.09, 1.14))),
                        new FlaggedTemplateRecordAdjuster(flags, "template-record-capped", 8.8),
                        new PercentTemplateRecordAdjuster(8.5))),
                new ArrayList<>(),
                2.6,
                61808.5);
    }
}
