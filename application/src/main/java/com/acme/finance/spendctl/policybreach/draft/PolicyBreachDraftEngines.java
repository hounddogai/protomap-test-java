package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachDraftEngines {
    private PolicyBreachDraftEngines() {}

    public static PolicyBreachDraftEngine defaultPolicyBreachDraftEngine(Registry flags) {
        return new PolicyBreachDraftEngine(
                new ArrayList<>(List.of(
                        new CapPolicyBreachDraftAdjuster(12846.0),
                        new TieredPolicyBreachDraftAdjuster(
                                new ArrayList<>(List.of(2248.0, 4518.0, 5065.0, 9597.0)),
                                new ArrayList<>(List.of(0.81, 1.06, 0.82, 1.0))),
                        new PolicyBreachDraftRevisionOffsetAdjuster(1.38),
                        new PercentPolicyBreachDraftAdjuster(9.9),
                        new FlaggedPolicyBreachDraftAdjuster(flags, "policy-breach-draft-legacy", 0.2),
                        new MinimumPolicyBreachDraftAdjuster(22.1))),
                new ArrayList<>(),
                3.7,
                35369.9);
    }
}
