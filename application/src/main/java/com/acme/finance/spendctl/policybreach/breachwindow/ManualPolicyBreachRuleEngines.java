package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualPolicyBreachRuleEngines {
    private ManualPolicyBreachRuleEngines() {}

    public static ManualPolicyBreachRuleEngine defaultManualPolicyBreachRuleEngine(Registry flags) {
        return new ManualPolicyBreachRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumManualPolicyBreachRuleAdjuster(7.6),
                        new CapManualPolicyBreachRuleAdjuster(44404.0),
                        new FlaggedManualPolicyBreachRuleAdjuster(flags, "manual-policy-breach-rule-batched", 2.7),
                        new TieredManualPolicyBreachRuleAdjuster(
                                new ArrayList<>(List.of(3365.0, 5549.0, 6200.0)),
                                new ArrayList<>(List.of(0.92, 0.84, 1.03))))),
                new ArrayList<>(),
                3.4,
                87706.6);
    }
}
