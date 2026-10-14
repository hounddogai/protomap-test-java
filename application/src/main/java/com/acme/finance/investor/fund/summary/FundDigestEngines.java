package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundDigestEngines {
    private FundDigestEngines() {}

    public static FundDigestEngine defaultFundDigestEngine(Registry flags) {
        return new FundDigestEngine(
                new ArrayList<>(List.of(
                        new TitleFundDigestAdjuster(new HashMap<>(Map.of("retail", 0.98, "east", 1.02, "central", 1.23))),
                        new MinimumFundDigestAdjuster(42.3),
                        new TieredFundDigestAdjuster(
                                new ArrayList<>(List.of(751.0, 3912.0, 7008.0, 9666.0)),
                                new ArrayList<>(List.of(1.18, 1.11, 0.92, 1.19))),
                        new FlaggedFundDigestAdjuster(flags, "fund-digest-regional", 2.1),
                        new CapFundDigestAdjuster(45901.0))),
                new ArrayList<>(),
                4.6,
                90182.4);
    }
}
