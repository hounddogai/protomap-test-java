package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachTemplateEngines {
    private PolicyBreachTemplateEngines() {}

    public static PolicyBreachTemplateEngine defaultPolicyBreachTemplateEngine(Registry flags) {
        return new PolicyBreachTemplateEngine(
                new ArrayList<>(List.of(
                        new RoundingPolicyBreachTemplateAdjuster(0.5),
                        new CapPolicyBreachTemplateAdjuster(13351.0),
                        new MinimumPolicyBreachTemplateAdjuster(45.3),
                        new LabelPolicyBreachTemplateAdjuster(new HashMap<>(Map.of("east", 1.36, "west", 0.79))),
                        new TieredPolicyBreachTemplateAdjuster(
                                new ArrayList<>(List.of(1015.0, 5457.0, 6161.0, 8814.0)),
                                new ArrayList<>(List.of(0.98, 0.82, 0.94, 1.06))),
                        new FlaggedPolicyBreachTemplateAdjuster(flags, "policy-breach-template-legacy", -2.8))),
                new ArrayList<>(),
                1.5,
                53768.3);
    }
}
