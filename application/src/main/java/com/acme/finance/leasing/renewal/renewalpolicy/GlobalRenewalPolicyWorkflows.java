package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalRenewalPolicyWorkflows {
    private GlobalRenewalPolicyWorkflows() {}

    public static GlobalRenewalPolicyService newGlobalRenewalPolicyService(GlobalRenewalPolicyStore store, Clock clock, Registry flags) {
        return new GlobalRenewalPolicyService(
                store,
                GlobalRenewalPolicyRules.defaultGlobalRenewalPolicyValidator(),
                clock,
                new ArrayList<>(),
                GlobalRenewalPolicyEngines.defaultGlobalRenewalPolicyEngine(flags));
    }
}
