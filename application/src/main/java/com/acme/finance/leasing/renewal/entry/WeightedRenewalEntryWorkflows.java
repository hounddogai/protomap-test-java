package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedRenewalEntryWorkflows {
    private WeightedRenewalEntryWorkflows() {}

    public static WeightedRenewalEntryDesk newWeightedRenewalEntryDesk(WeightedRenewalEntryStore store, Clock clock) {
        return new WeightedRenewalEntryDesk(
                store,
                WeightedRenewalEntryRules.defaultWeightedRenewalEntryValidator(),
                clock,
                new ArrayList<>(),
                WeightedRenewalEntryEngines.defaultWeightedRenewalEntryEngine());
    }
}
