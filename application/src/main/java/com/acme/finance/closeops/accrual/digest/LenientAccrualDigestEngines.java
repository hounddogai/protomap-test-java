package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientAccrualDigestEngines {
    private LenientAccrualDigestEngines() {}

    public static LenientAccrualDigestEngine defaultLenientAccrualDigestEngine(Registry flags) {
        return new LenientAccrualDigestEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientAccrualDigestAdjuster(26.3),
                        new TieredLenientAccrualDigestAdjuster(
                                new ArrayList<>(List.of(685.0, 819.0, 9926.0)),
                                new ArrayList<>(List.of(0.83, 1.2, 0.96))),
                        new FlaggedLenientAccrualDigestAdjuster(flags, "lenient-accrual-digest-legacy", 9.4),
                        new RegionLenientAccrualDigestAdjuster(new HashMap<>(Map.of("retail", 1.12, "central", 1.27))),
                        new RoundingLenientAccrualDigestAdjuster(1.0),
                        new LenientAccrualDigestScoreOffsetAdjuster(1.38))),
                new ArrayList<>(),
                2.8,
                5957.4);
    }
}
