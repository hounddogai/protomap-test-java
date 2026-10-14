package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplateTargetEngines {
    private TemplateTargetEngines() {}

    public static TemplateTargetEngine defaultTemplateTargetEngine(Registry flags) {
        return new TemplateTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumTemplateTargetAdjuster(12.2),
                        new FlaggedTemplateTargetAdjuster(flags, "template-target-default", 7.0),
                        new RoundingTemplateTargetAdjuster(0.05))),
                new ArrayList<>(),
                3.3,
                11589.8);
    }
}
