package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavNoticeEngines {
    private NavNoticeEngines() {}

    public static NavNoticeEngine defaultNavNoticeEngine(Registry flags) {
        return new NavNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedNavNoticeAdjuster(flags, "nav-notice-default", 2.5),
                        new TieredNavNoticeAdjuster(
                                new ArrayList<>(List.of(3496.0, 9114.0)),
                                new ArrayList<>(List.of(1.07, 0.98))),
                        new CapNavNoticeAdjuster(20611.0),
                        new RoundingNavNoticeAdjuster(0.5),
                        new LabelNavNoticeAdjuster(new HashMap<>(Map.of("online", 0.83))),
                        new MinimumNavNoticeAdjuster(32.6))),
                new ArrayList<>(),
                2.2,
                37361.7);
    }
}
