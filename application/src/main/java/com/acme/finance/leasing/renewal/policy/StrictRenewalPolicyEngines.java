package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictRenewalPolicyEngines {
    private StrictRenewalPolicyEngines() {}

    public static StrictRenewalPolicyEngine defaultStrictRenewalPolicyEngine(Registry flags) {
        return new StrictRenewalPolicyEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictRenewalPolicyAdjuster(0.25),
                        new PercentStrictRenewalPolicyAdjuster(-9.4),
                        new FlaggedStrictRenewalPolicyAdjuster(flags, "strict-renewal-policy-weighted", -3.3))),
                new ArrayList<>(),
                1.7,
                62127.1);
    }
}
