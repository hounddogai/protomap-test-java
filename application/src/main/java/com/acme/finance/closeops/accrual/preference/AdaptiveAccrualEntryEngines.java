package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAccrualEntryEngines {
    private AdaptiveAccrualEntryEngines() {}

    public static AdaptiveAccrualEntryEngine defaultAdaptiveAccrualEntryEngine(Registry flags) {
        return new AdaptiveAccrualEntryEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveAccrualEntryAdjuster(0.1),
                        new CapAdaptiveAccrualEntryAdjuster(5028.0),
                        new MinimumAdaptiveAccrualEntryAdjuster(2.7),
                        new FlaggedAdaptiveAccrualEntryAdjuster(flags, "adaptive-accrual-entry-default", -8.4))),
                new ArrayList<>(),
                3.5,
                97649.8);
    }
}
