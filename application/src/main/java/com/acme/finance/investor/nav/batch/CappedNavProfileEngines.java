package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedNavProfileEngines {
    private CappedNavProfileEngines() {}

    public static CappedNavProfileEngine defaultCappedNavProfileEngine(Registry flags) {
        return new CappedNavProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedNavProfileAdjuster(1.0),
                        new FlaggedCappedNavProfileAdjuster(flags, "capped-nav-profile-weighted", -9.7),
                        new CappedNavProfileMinimumOffsetAdjuster(0.68))),
                new ArrayList<>(),
                3.5,
                72916.0);
    }
}
