package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ProvisionAdjustmentWorkflows {
    private ProvisionAdjustmentWorkflows() {}

    public static ProvisionAdjustmentDesk newProvisionAdjustmentDesk(ProvisionAdjustmentStore store, Clock clock, Registry flags) {
        return new ProvisionAdjustmentDesk(
                store,
                ProvisionAdjustmentRules.defaultProvisionAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                ProvisionAdjustmentEngines.defaultProvisionAdjustmentEngine(flags));
    }
}
