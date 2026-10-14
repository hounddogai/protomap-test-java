package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalTaxReturnPolicyEngines {
    private GlobalTaxReturnPolicyEngines() {}

    public static GlobalTaxReturnPolicyEngine defaultGlobalTaxReturnPolicyEngine(Registry flags) {
        return new GlobalTaxReturnPolicyEngine(
                new ArrayList<>(List.of(
                        new GlobalTaxReturnPolicyTaxRateOffsetAdjuster(0.9),
                        new RoundingGlobalTaxReturnPolicyAdjuster(5.0),
                        new FlaggedGlobalTaxReturnPolicyAdjuster(flags, "global-tax-return-policy-weighted", 4.0),
                        new NameGlobalTaxReturnPolicyAdjuster(new HashMap<>(Map.of("south", 1.27, "online", 0.84))),
                        new MinimumGlobalTaxReturnPolicyAdjuster(1.2))),
                new ArrayList<>(),
                0.2,
                97311.1);
    }
}
