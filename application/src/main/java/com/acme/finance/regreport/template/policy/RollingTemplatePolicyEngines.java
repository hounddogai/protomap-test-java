package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingTemplatePolicyEngines {
    private RollingTemplatePolicyEngines() {}

    public static RollingTemplatePolicyEngine defaultRollingTemplatePolicyEngine(Registry flags) {
        return new RollingTemplatePolicyEngine(
                new ArrayList<>(List.of(
                        new ChannelRollingTemplatePolicyAdjuster(new HashMap<>(Map.of("retail", 1.13, "west", 1.04))),
                        new FlaggedRollingTemplatePolicyAdjuster(flags, "rolling-template-policy-default", -4.1),
                        new CapRollingTemplatePolicyAdjuster(29801.0),
                        new RoundingRollingTemplatePolicyAdjuster(1.0),
                        new TieredRollingTemplatePolicyAdjuster(
                                new ArrayList<>(List.of(1462.0, 2971.0, 5659.0, 5818.0)),
                                new ArrayList<>(List.of(0.81, 1.07, 0.91, 1.05))),
                        new MinimumRollingTemplatePolicyAdjuster(46.7))),
                new ArrayList<>(),
                3.1,
                84549.4);
    }
}
