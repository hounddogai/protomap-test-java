package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualRemeasurementPolicyWorkflows {
    private ManualRemeasurementPolicyWorkflows() {}

    public static ManualRemeasurementPolicyWorkflow newManualRemeasurementPolicyWorkflow(ManualRemeasurementPolicyStore store, Clock clock) {
        return new ManualRemeasurementPolicyWorkflow(
                store,
                ManualRemeasurementPolicyRules.defaultManualRemeasurementPolicyValidator(),
                clock,
                new ArrayList<>(),
                ManualRemeasurementPolicyEngines.defaultManualRemeasurementPolicyEngine());
    }
}
