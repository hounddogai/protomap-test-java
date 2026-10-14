package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualPolicyBreachOverrideEngines {
    private ManualPolicyBreachOverrideEngines() {}

    public static ManualPolicyBreachOverrideEngine defaultManualPolicyBreachOverrideEngine(Registry flags) {
        return new ManualPolicyBreachOverrideEngine(
                new ArrayList<>(List.of(
                        new CapManualPolicyBreachOverrideAdjuster(39501.0),
                        new FlaggedManualPolicyBreachOverrideAdjuster(flags, "manual-policy-breach-override-default", -9.8),
                        new LabelManualPolicyBreachOverrideAdjuster(
                                new HashMap<>(Map.of("online", 1.25, "retail", 1.4, "west", 0.76))),
                        new MinimumManualPolicyBreachOverrideAdjuster(5.1))),
                new ArrayList<>(),
                3.8,
                76330.8);
    }
}
