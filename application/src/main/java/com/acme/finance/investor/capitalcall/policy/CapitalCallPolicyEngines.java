package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallPolicyEngines {
    private CapitalCallPolicyEngines() {}

    public static CapitalCallPolicyEngine defaultCapitalCallPolicyEngine(Registry flags) {
        return new CapitalCallPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredCapitalCallPolicyAdjuster(
                                new ArrayList<>(List.of(1871.0, 5578.0, 6024.0, 8708.0)),
                                new ArrayList<>(List.of(1.14, 1.01, 0.99, 0.88))),
                        new PercentCapitalCallPolicyAdjuster(-2.2),
                        new FlaggedCapitalCallPolicyAdjuster(flags, "capital-call-policy-weighted", -5.5))),
                new ArrayList<>(),
                4.2,
                49786.6);
    }
}
