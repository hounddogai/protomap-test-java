package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepPolicyWorkflows {
    private SweepPolicyWorkflows() {}

    public static SweepPolicyService newSweepPolicyService(SweepPolicyStore store, Clock clock) {
        return new SweepPolicyService(store, SweepPolicyRules.defaultSweepPolicyValidator(), clock, new ArrayList<>());
    }
}
