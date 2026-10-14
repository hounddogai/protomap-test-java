package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientSweepPolicyWorkflows {
    private LenientSweepPolicyWorkflows() {}

    public static LenientSweepPolicyWorkflow newLenientSweepPolicyWorkflow(LenientSweepPolicyStore store, Clock clock) {
        return new LenientSweepPolicyWorkflow(
                store,
                LenientSweepPolicyRules.defaultLenientSweepPolicyValidator(),
                clock,
                new ArrayList<>(),
                LenientSweepPolicyEngines.defaultLenientSweepPolicyEngine());
    }
}
