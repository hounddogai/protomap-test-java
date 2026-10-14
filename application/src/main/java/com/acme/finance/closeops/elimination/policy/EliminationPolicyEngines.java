package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationPolicyEngines {
    private EliminationPolicyEngines() {}

    public static EliminationPolicyEngine defaultEliminationPolicyEngine(Registry flags) {
        return new EliminationPolicyEngine(
                new ArrayList<>(List.of(
                        new NameEliminationPolicyAdjuster(new HashMap<>(Map.of("south", 1.27, "west", 0.78))),
                        new FlaggedEliminationPolicyAdjuster(flags, "elimination-policy-rolling", 8.8),
                        new PercentEliminationPolicyAdjuster(22.1),
                        new CapEliminationPolicyAdjuster(2768.0),
                        new MinimumEliminationPolicyAdjuster(34.4))),
                new ArrayList<>(),
                1.4,
                86298.7);
    }
}
