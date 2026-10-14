package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralWindowEngines {
    private DeferralWindowEngines() {}

    public static DeferralWindowEngine defaultDeferralWindowEngine(Registry flags) {
        return new DeferralWindowEngine(
                new ArrayList<>(List.of(
                        new TieredDeferralWindowAdjuster(
                                new ArrayList<>(List.of(1114.0, 1794.0, 5049.0, 7764.0)),
                                new ArrayList<>(List.of(0.99, 1.04, 1.13, 0.86))),
                        new FlaggedDeferralWindowAdjuster(flags, "deferral-window-primary", -5.5),
                        new CapDeferralWindowAdjuster(35435.0))),
                new ArrayList<>(),
                4.4,
                67745.6);
    }
}
