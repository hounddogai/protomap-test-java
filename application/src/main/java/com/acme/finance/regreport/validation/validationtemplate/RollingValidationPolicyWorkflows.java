package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingValidationPolicyWorkflows {
    private RollingValidationPolicyWorkflows() {}

    public static RollingValidationPolicyManager newRollingValidationPolicyManager(RollingValidationPolicyStore store, Clock clock) {
        return new RollingValidationPolicyManager(
                store,
                RollingValidationPolicyRules.defaultRollingValidationPolicyValidator(),
                clock,
                new ArrayList<>(),
                RollingValidationPolicyEngines.defaultRollingValidationPolicyEngine());
    }
}
