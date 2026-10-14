package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackRenewalPolicyEngines {
    private FallbackRenewalPolicyEngines() {}

    public static FallbackRenewalPolicyEngine defaultFallbackRenewalPolicyEngine(Registry flags) {
        return new FallbackRenewalPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackRenewalPolicyAdjuster(5.3),
                        new MinimumFallbackRenewalPolicyAdjuster(39.0),
                        new FlaggedFallbackRenewalPolicyAdjuster(flags, "fallback-renewal-policy-fallback", -5.2),
                        new FallbackRenewalPolicyCostOffsetAdjuster(1.36))),
                new ArrayList<>(),
                2.0,
                62173.0);
    }
}
