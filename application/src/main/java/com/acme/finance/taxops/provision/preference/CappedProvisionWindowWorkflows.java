package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedProvisionWindowWorkflows {
    private CappedProvisionWindowWorkflows() {}

    public static CappedProvisionWindowWorkflow newCappedProvisionWindowWorkflow(CappedProvisionWindowStore store, Clock clock, Registry flags) {
        return new CappedProvisionWindowWorkflow(
                store,
                CappedProvisionWindowRules.defaultCappedProvisionWindowValidator(),
                clock,
                new ArrayList<>(),
                CappedProvisionWindowEngines.defaultCappedProvisionWindowEngine(flags));
    }
}
