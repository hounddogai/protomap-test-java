package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalRenewalPolicyEngines {
    private GlobalRenewalPolicyEngines() {}

    public static GlobalRenewalPolicyEngine defaultGlobalRenewalPolicyEngine(Registry flags) {
        return new GlobalRenewalPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalRenewalPolicyAdjuster(-20.9),
                        new RoundingGlobalRenewalPolicyAdjuster(1.0),
                        new FlaggedGlobalRenewalPolicyAdjuster(flags, "global-renewal-policy-scheduled", 1.1),
                        new MinimumGlobalRenewalPolicyAdjuster(43.7))),
                new ArrayList<>(),
                4.6,
                3480.1);
    }
}
