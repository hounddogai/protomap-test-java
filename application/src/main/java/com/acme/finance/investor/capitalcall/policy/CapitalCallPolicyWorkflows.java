package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CapitalCallPolicyWorkflows {
    private CapitalCallPolicyWorkflows() {}

    public static CapitalCallPolicyDesk newCapitalCallPolicyDesk(CapitalCallPolicyStore store, Clock clock, Registry flags) {
        return new CapitalCallPolicyDesk(
                store,
                CapitalCallPolicyRules.defaultCapitalCallPolicyValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallPolicyEngines.defaultCapitalCallPolicyEngine(flags));
    }
}
