package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedProvisionExceptionWorkflows {
    private CappedProvisionExceptionWorkflows() {}

    public static CappedProvisionExceptionWorkflow newCappedProvisionExceptionWorkflow(CappedProvisionExceptionStore store, Clock clock) {
        return new CappedProvisionExceptionWorkflow(
                store,
                CappedProvisionExceptionRules.defaultCappedProvisionExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
