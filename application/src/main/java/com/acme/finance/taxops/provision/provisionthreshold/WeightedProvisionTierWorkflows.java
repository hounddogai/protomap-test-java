package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedProvisionTierWorkflows {
    private WeightedProvisionTierWorkflows() {}

    public static WeightedProvisionTierDesk newWeightedProvisionTierDesk(WeightedProvisionTierStore store, Clock clock, Registry flags) {
        return new WeightedProvisionTierDesk(
                store,
                WeightedProvisionTierRules.defaultWeightedProvisionTierValidator(),
                clock,
                new ArrayList<>(),
                WeightedProvisionTierEngines.defaultWeightedProvisionTierEngine(flags));
    }
}
