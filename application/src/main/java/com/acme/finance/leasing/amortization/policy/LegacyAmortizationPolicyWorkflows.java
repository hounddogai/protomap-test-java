package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyAmortizationPolicyWorkflows {
    private LegacyAmortizationPolicyWorkflows() {}

    public static LegacyAmortizationPolicyWorkflow newLegacyAmortizationPolicyWorkflow(LegacyAmortizationPolicyStore store, Clock clock, Registry flags) {
        return new LegacyAmortizationPolicyWorkflow(
                store,
                LegacyAmortizationPolicyRules.defaultLegacyAmortizationPolicyValidator(),
                clock,
                new ArrayList<>(),
                LegacyAmortizationPolicyEngines.defaultLegacyAmortizationPolicyEngine(flags));
    }
}
