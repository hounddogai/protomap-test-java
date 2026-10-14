package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPolicyBreachWindowEngines {
    private LegacyPolicyBreachWindowEngines() {}

    public static LegacyPolicyBreachWindowEngine defaultLegacyPolicyBreachWindowEngine(Registry flags) {
        return new LegacyPolicyBreachWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyPolicyBreachWindowAdjuster(flags, "legacy-policy-breach-window-weighted", 6.8),
                        new NameLegacyPolicyBreachWindowAdjuster(new HashMap<>(Map.of("online", 0.88))),
                        new LegacyPolicyBreachWindowRetriesOffsetAdjuster(0.53),
                        new MinimumLegacyPolicyBreachWindowAdjuster(45.8))),
                new ArrayList<>(),
                0.9,
                11431.1);
    }
}
