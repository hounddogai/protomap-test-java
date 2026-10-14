package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualPolicyBreachRecordWorkflows {
    private ManualPolicyBreachRecordWorkflows() {}

    public static ManualPolicyBreachRecordWorkflow newManualPolicyBreachRecordWorkflow(ManualPolicyBreachRecordStore store, Clock clock) {
        return new ManualPolicyBreachRecordWorkflow(
                store,
                ManualPolicyBreachRecordRules.defaultManualPolicyBreachRecordValidator(),
                clock,
                new ArrayList<>(),
                ManualPolicyBreachRecordEngines.defaultManualPolicyBreachRecordEngine());
    }
}
