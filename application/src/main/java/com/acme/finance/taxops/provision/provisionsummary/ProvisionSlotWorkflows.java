package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ProvisionSlotWorkflows {
    private ProvisionSlotWorkflows() {}

    public static ProvisionSlotDesk newProvisionSlotDesk(ProvisionSlotStore store, Clock clock, Registry flags) {
        return new ProvisionSlotDesk(
                store,
                ProvisionSlotRules.defaultProvisionSlotValidator(),
                clock,
                new ArrayList<>(),
                ProvisionSlotEngines.defaultProvisionSlotEngine(flags));
    }
}
