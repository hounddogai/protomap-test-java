package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalSpendLimitDigestEngines {
    private GlobalSpendLimitDigestEngines() {}

    public static GlobalSpendLimitDigestEngine defaultGlobalSpendLimitDigestEngine() {
        return new GlobalSpendLimitDigestEngine(
                new ArrayList<>(List.of(
                        new TitleGlobalSpendLimitDigestAdjuster(new HashMap<>(Map.of("retail", 0.86, "central", 1.26))),
                        new TieredGlobalSpendLimitDigestAdjuster(
                                new ArrayList<>(List.of(3664.0, 8475.0, 8937.0)),
                                new ArrayList<>(List.of(0.93, 1.14, 0.98))),
                        new CapGlobalSpendLimitDigestAdjuster(24956.0))),
                new ArrayList<>(),
                3.0,
                34469.3);
    }
}
