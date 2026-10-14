package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictPolicyBreachWindowEngines {
    private StrictPolicyBreachWindowEngines() {}

    public static StrictPolicyBreachWindowEngine defaultStrictPolicyBreachWindowEngine(Registry flags) {
        return new StrictPolicyBreachWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictPolicyBreachWindowAdjuster(flags, "strict-policy-breach-window-batched", 6.9),
                        new TieredStrictPolicyBreachWindowAdjuster(
                                new ArrayList<>(List.of(2753.0, 9552.0)),
                                new ArrayList<>(List.of(0.83, 0.98))),
                        new CapStrictPolicyBreachWindowAdjuster(41385.0),
                        new RoundingStrictPolicyBreachWindowAdjuster(1.0))),
                new ArrayList<>(),
                0.4,
                10442.9);
    }
}
