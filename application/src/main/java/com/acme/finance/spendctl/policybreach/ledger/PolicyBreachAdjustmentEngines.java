package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachAdjustmentEngines {
    private PolicyBreachAdjustmentEngines() {}

    public static PolicyBreachAdjustmentEngine defaultPolicyBreachAdjustmentEngine(Registry flags) {
        return new PolicyBreachAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedPolicyBreachAdjustmentAdjuster(flags, "policy-breach-adjustment-weighted", 7.2),
                        new CapPolicyBreachAdjustmentAdjuster(7458.0),
                        new PolicyBreachAdjustmentSequenceOffsetAdjuster(0.03),
                        new RoundingPolicyBreachAdjustmentAdjuster(0.25),
                        new PercentPolicyBreachAdjustmentAdjuster(7.9))),
                new ArrayList<>(),
                4.7,
                50292.6);
    }
}
