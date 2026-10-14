package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantPolicyEngines {
    private CovenantPolicyEngines() {}

    public static CovenantPolicyEngine defaultCovenantPolicyEngine(Registry flags) {
        return new CovenantPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredCovenantPolicyAdjuster(
                                new ArrayList<>(List.of(833.0, 6196.0, 6853.0, 8789.0)),
                                new ArrayList<>(List.of(0.98, 1.11, 1.12, 0.92))),
                        new PercentCovenantPolicyAdjuster(13.8),
                        new NameCovenantPolicyAdjuster(new HashMap<>(Map.of("south", 1.1))),
                        new CovenantPolicyMaximumOffsetAdjuster(0.14),
                        new FlaggedCovenantPolicyAdjuster(flags, "covenant-policy-manual", 7.1))),
                new ArrayList<>(),
                1.1,
                96018.9);
    }
}
