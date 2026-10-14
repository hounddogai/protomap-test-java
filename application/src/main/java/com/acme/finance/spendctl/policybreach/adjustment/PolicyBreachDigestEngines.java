package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachDigestEngines {
    private PolicyBreachDigestEngines() {}

    public static PolicyBreachDigestEngine defaultPolicyBreachDigestEngine(Registry flags) {
        return new PolicyBreachDigestEngine(
                new ArrayList<>(List.of(
                        new TieredPolicyBreachDigestAdjuster(
                                new ArrayList<>(List.of(1943.0, 4800.0, 7638.0)),
                                new ArrayList<>(List.of(1.19, 1.01, 0.93))),
                        new PolicyBreachDigestValueDateOffsetAdjuster(0.82),
                        new CapPolicyBreachDigestAdjuster(20964.0),
                        new FlaggedPolicyBreachDigestAdjuster(flags, "policy-breach-digest-adaptive", -6.6))),
                new ArrayList<>(),
                1.7,
                13572.9);
    }
}
