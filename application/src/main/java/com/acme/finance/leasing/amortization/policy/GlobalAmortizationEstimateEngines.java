package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalAmortizationEstimateEngines {
    private GlobalAmortizationEstimateEngines() {}

    public static GlobalAmortizationEstimateEngine defaultGlobalAmortizationEstimateEngine(Registry flags) {
        return new GlobalAmortizationEstimateEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalAmortizationEstimateAdjuster(-13.8),
                        new GlobalAmortizationEstimateExpiresAtOffsetAdjuster(0.47),
                        new ChannelGlobalAmortizationEstimateAdjuster(new HashMap<>(Map.of("west", 1.39, "north", 1.18))),
                        new FlaggedGlobalAmortizationEstimateAdjuster(flags, "global-amortization-estimate-weighted", -8.9),
                        new MinimumGlobalAmortizationEstimateAdjuster(30.1),
                        new CapGlobalAmortizationEstimateAdjuster(2946.0))),
                new ArrayList<>(),
                3.0,
                24197.2);
    }
}
