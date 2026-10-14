package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RemeasurementPolicyWorkflows {
    private RemeasurementPolicyWorkflows() {}

    public static RemeasurementPolicyWorkflow newRemeasurementPolicyWorkflow(RemeasurementPolicyStore store, Clock clock, Registry flags) {
        return new RemeasurementPolicyWorkflow(
                store,
                RemeasurementPolicyRules.defaultRemeasurementPolicyValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementPolicyEngines.defaultRemeasurementPolicyEngine(flags));
    }
}
