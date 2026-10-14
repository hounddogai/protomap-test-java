package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingStatutoryReturnEstimateEngines {
    private RollingStatutoryReturnEstimateEngines() {}

    public static RollingStatutoryReturnEstimateEngine defaultRollingStatutoryReturnEstimateEngine(Registry flags) {
        return new RollingStatutoryReturnEstimateEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingStatutoryReturnEstimateAdjuster(0.7),
                        new RollingStatutoryReturnEstimateBatchSizeOffsetAdjuster(0.57),
                        new FlaggedRollingStatutoryReturnEstimateAdjuster(
                                flags,
                                "rolling-statutory-return-estimate-manual",
                                -6.8),
                        new CapRollingStatutoryReturnEstimateAdjuster(14551.0))),
                new ArrayList<>(),
                0.5,
                33252.3);
    }
}
