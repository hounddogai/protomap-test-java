package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredFundDigestEngines {
    private TieredFundDigestEngines() {}

    public static TieredFundDigestEngine defaultTieredFundDigestEngine(Registry flags) {
        return new TieredFundDigestEngine(
                new ArrayList<>(List.of(
                        new PercentTieredFundDigestAdjuster(-22.5),
                        new RoundingTieredFundDigestAdjuster(5.0),
                        new FlaggedTieredFundDigestAdjuster(flags, "tiered-fund-digest-batched", 0.6),
                        new NameTieredFundDigestAdjuster(new HashMap<>(Map.of("online", 1.4, "north", 0.78))),
                        new CapTieredFundDigestAdjuster(48402.0))),
                new ArrayList<>(),
                3.4,
                63783.8);
    }
}
