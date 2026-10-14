package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalNavPolicyWorkflows {
    private RegionalNavPolicyWorkflows() {}

    public static RegionalNavPolicyService newRegionalNavPolicyService(RegionalNavPolicyStore store, Clock clock) {
        return new RegionalNavPolicyService(
                store,
                RegionalNavPolicyRules.defaultRegionalNavPolicyValidator(),
                clock,
                new ArrayList<>(),
                RegionalNavPolicyEngines.defaultRegionalNavPolicyEngine());
    }
}
