package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalDeferralGroupEngines {
    private GlobalDeferralGroupEngines() {}

    public static GlobalDeferralGroupEngine defaultGlobalDeferralGroupEngine(Registry flags) {
        return new GlobalDeferralGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalDeferralGroupAdjuster(flags, "global-deferral-group-seasonal", -0.3),
                        new PercentGlobalDeferralGroupAdjuster(3.2),
                        new CapGlobalDeferralGroupAdjuster(3696.0))),
                new ArrayList<>(),
                2.1,
                55418.0);
    }
}
