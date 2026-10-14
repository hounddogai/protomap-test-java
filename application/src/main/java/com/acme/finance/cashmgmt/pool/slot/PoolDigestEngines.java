package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolDigestEngines {
    private PoolDigestEngines() {}

    public static PoolDigestEngine defaultPoolDigestEngine() {
        return new PoolDigestEngine(
                new ArrayList<>(List.of(
                        new NamePoolDigestAdjuster(new HashMap<>(Map.of("west", 1.33, "east", 1.07, "central", 0.92))),
                        new CapPoolDigestAdjuster(31790.0),
                        new MinimumPoolDigestAdjuster(46.6))),
                new ArrayList<>(),
                0.5,
                66151.8);
    }
}
