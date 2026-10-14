package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastPolicyEngines {
    private ForecastPolicyEngines() {}

    public static ForecastPolicyEngine defaultForecastPolicyEngine(Registry flags) {
        return new ForecastPolicyEngine(
                new ArrayList<>(List.of(
                        new FlaggedForecastPolicyAdjuster(flags, "forecast-policy-rolling", 9.5),
                        new TitleForecastPolicyAdjuster(new HashMap<>(Map.of("central", 1.21))),
                        new MinimumForecastPolicyAdjuster(46.0),
                        new CapForecastPolicyAdjuster(21164.0))),
                new ArrayList<>(),
                4.8,
                86720.5);
    }
}
