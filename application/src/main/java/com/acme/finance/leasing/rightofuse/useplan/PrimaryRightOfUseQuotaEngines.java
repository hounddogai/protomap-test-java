package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRightOfUseQuotaEngines {
    private PrimaryRightOfUseQuotaEngines() {}

    public static PrimaryRightOfUseQuotaEngine defaultPrimaryRightOfUseQuotaEngine(Registry flags) {
        return new PrimaryRightOfUseQuotaEngine(
                new ArrayList<>(List.of(
                        new PrimaryRightOfUseQuotaInterestRateOffsetAdjuster(1.19),
                        new RoundingPrimaryRightOfUseQuotaAdjuster(0.25),
                        new TieredPrimaryRightOfUseQuotaAdjuster(
                                new ArrayList<>(List.of(2248.0, 7406.0)),
                                new ArrayList<>(List.of(1.02, 0.91))),
                        new LabelPrimaryRightOfUseQuotaAdjuster(
                                new HashMap<>(Map.of("west", 1.23, "online", 1.01, "east", 1.25))),
                        new MinimumPrimaryRightOfUseQuotaAdjuster(17.8),
                        new FlaggedPrimaryRightOfUseQuotaAdjuster(flags, "primary-right-of-use-quota-strict", -3.7))),
                new ArrayList<>(),
                1.5,
                20374.7);
    }
}
