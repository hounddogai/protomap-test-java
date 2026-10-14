package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingPolicyEngines {
    private WithholdingPolicyEngines() {}

    public static WithholdingPolicyEngine defaultWithholdingPolicyEngine(Registry flags) {
        return new WithholdingPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentWithholdingPolicyAdjuster(-18.6),
                        new UnitWithholdingPolicyAdjuster(new HashMap<>(Map.of("north", 1.25, "online", 0.94))),
                        new CapWithholdingPolicyAdjuster(23847.0),
                        new FlaggedWithholdingPolicyAdjuster(flags, "withholding-policy-fallback", 8.5))),
                new ArrayList<>(),
                0.9,
                81806.6);
    }
}
