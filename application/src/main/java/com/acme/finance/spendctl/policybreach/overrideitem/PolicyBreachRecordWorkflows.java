package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachRecordWorkflows {
    private PolicyBreachRecordWorkflows() {}

    public static PolicyBreachRecordManager newPolicyBreachRecordManager(PolicyBreachRecordStore store, Clock clock) {
        return new PolicyBreachRecordManager(
                store,
                PolicyBreachRecordRules.defaultPolicyBreachRecordValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachRecordEngines.defaultPolicyBreachRecordEngine());
    }
}
