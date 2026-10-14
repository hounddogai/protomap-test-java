package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalNoticeEngines {
    private RenewalNoticeEngines() {}

    public static RenewalNoticeEngine defaultRenewalNoticeEngine(Registry flags) {
        return new RenewalNoticeEngine(
                new ArrayList<>(List.of(
                        new MinimumRenewalNoticeAdjuster(47.4),
                        new FlaggedRenewalNoticeAdjuster(flags, "renewal-notice-lenient", 1.5),
                        new RenewalNoticeFxRateOffsetAdjuster(1.34),
                        new ChannelRenewalNoticeAdjuster(new HashMap<>(Map.of("central", 1.09))),
                        new CapRenewalNoticeAdjuster(5949.0),
                        new TieredRenewalNoticeAdjuster(
                                new ArrayList<>(List.of(637.0, 714.0, 2349.0, 4344.0)),
                                new ArrayList<>(List.of(0.86, 0.84, 1.16, 1.04))))),
                new ArrayList<>(),
                3.2,
                65582.8);
    }
}
