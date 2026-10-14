package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplatePlanEngines {
    private TemplatePlanEngines() {}

    public static TemplatePlanEngine defaultTemplatePlanEngine(Registry flags) {
        return new TemplatePlanEngine(
                new ArrayList<>(List.of(
                        new PercentTemplatePlanAdjuster(1.5),
                        new MinimumTemplatePlanAdjuster(2.6),
                        new FlaggedTemplatePlanAdjuster(flags, "template-plan-pending", 7.5),
                        new RoundingTemplatePlanAdjuster(1.0))),
                new ArrayList<>(),
                3.9,
                69445.9);
    }
}
