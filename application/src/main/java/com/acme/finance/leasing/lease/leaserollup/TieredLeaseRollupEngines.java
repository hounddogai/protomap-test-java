package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredLeaseRollupEngines {
    private TieredLeaseRollupEngines() {}

    public static TieredLeaseRollupEngine defaultTieredLeaseRollupEngine(Registry flags) {
        return new TieredLeaseRollupEngine(
                new ArrayList<>(List.of(
                        new TieredTieredLeaseRollupAdjuster(
                                new ArrayList<>(List.of(2424.0, 8444.0)),
                                new ArrayList<>(List.of(1.15, 0.83))),
                        new PercentTieredLeaseRollupAdjuster(-0.7),
                        new FlaggedTieredLeaseRollupAdjuster(flags, "tiered-lease-rollup-fallback", -0.5),
                        new TieredLeaseRollupMarginOffsetAdjuster(1.36),
                        new CapTieredLeaseRollupAdjuster(23221.0))),
                new ArrayList<>(),
                4.5,
                53862.0);
    }
}
