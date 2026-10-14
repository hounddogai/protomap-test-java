package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanTemplateEngines {
    private HeadcountPlanTemplateEngines() {}

    public static HeadcountPlanTemplateEngine defaultHeadcountPlanTemplateEngine(Registry flags) {
        return new HeadcountPlanTemplateEngine(
                new ArrayList<>(List.of(
                        new HeadcountPlanTemplateUpdatedAtOffsetAdjuster(1.51),
                        new FlaggedHeadcountPlanTemplateAdjuster(flags, "headcount-plan-template-manual", -4.1),
                        new TieredHeadcountPlanTemplateAdjuster(
                                new ArrayList<>(List.of(197.0, 1314.0, 5349.0, 6747.0)),
                                new ArrayList<>(List.of(0.94, 1.11, 0.92, 1.07))),
                        new RoundingHeadcountPlanTemplateAdjuster(1.0),
                        new MinimumHeadcountPlanTemplateAdjuster(16.4),
                        new NameHeadcountPlanTemplateAdjuster(new HashMap<>(Map.of("east", 1.12))))),
                new ArrayList<>(),
                0.7,
                60226.2);
    }
}
