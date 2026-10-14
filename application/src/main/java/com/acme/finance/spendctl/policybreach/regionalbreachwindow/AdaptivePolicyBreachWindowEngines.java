package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptivePolicyBreachWindowEngines {
    private AdaptivePolicyBreachWindowEngines() {}

    public static AdaptivePolicyBreachWindowEngine defaultAdaptivePolicyBreachWindowEngine(Registry flags) {
        return new AdaptivePolicyBreachWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptivePolicyBreachWindowAdjuster(0.5),
                        new PercentAdaptivePolicyBreachWindowAdjuster(-22.8),
                        new FlaggedAdaptivePolicyBreachWindowAdjuster(flags, "adaptive-policy-breach-window-strict", 3.5),
                        new TieredAdaptivePolicyBreachWindowAdjuster(
                                new ArrayList<>(List.of(5123.0, 5676.0, 6191.0, 8853.0)),
                                new ArrayList<>(List.of(0.83, 1.03, 0.88, 1.13))),
                        new MinimumAdaptivePolicyBreachWindowAdjuster(21.6))),
                new ArrayList<>(),
                4.8,
                88577.6);
    }
}
