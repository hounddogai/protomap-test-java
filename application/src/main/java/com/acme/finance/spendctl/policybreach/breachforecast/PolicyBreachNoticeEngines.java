package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachNoticeEngines {
    private PolicyBreachNoticeEngines() {}

    public static PolicyBreachNoticeEngine defaultPolicyBreachNoticeEngine(Registry flags) {
        return new PolicyBreachNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedPolicyBreachNoticeAdjuster(flags, "policy-breach-notice-capped", -4.6),
                        new PercentPolicyBreachNoticeAdjuster(-2.0),
                        new PolicyBreachNoticeValueDateOffsetAdjuster(0.35),
                        new RoundingPolicyBreachNoticeAdjuster(0.5),
                        new TieredPolicyBreachNoticeAdjuster(
                                new ArrayList<>(List.of(4762.0, 4946.0, 6569.0, 7330.0)),
                                new ArrayList<>(List.of(1.05, 1.11, 1.02, 0.86))))),
                new ArrayList<>(),
                0.8,
                22343.3);
    }
}
