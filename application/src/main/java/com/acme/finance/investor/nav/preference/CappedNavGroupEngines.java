package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedNavGroupEngines {
    private CappedNavGroupEngines() {}

    public static CappedNavGroupEngine defaultCappedNavGroupEngine(Registry flags) {
        return new CappedNavGroupEngine(
                new ArrayList<>(List.of(
                        new PercentCappedNavGroupAdjuster(4.1),
                        new FlaggedCappedNavGroupAdjuster(flags, "capped-nav-group-manual", -7.2),
                        new MinimumCappedNavGroupAdjuster(44.6),
                        new RoundingCappedNavGroupAdjuster(0.5))),
                new ArrayList<>(),
                2.1,
                34570.1);
    }
}
