package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedCreditLineManifestWorkflows {
    private WeightedCreditLineManifestWorkflows() {}

    public static WeightedCreditLineManifestDesk newWeightedCreditLineManifestDesk(WeightedCreditLineManifestStore store, Clock clock) {
        return new WeightedCreditLineManifestDesk(
                store,
                WeightedCreditLineManifestRules.defaultWeightedCreditLineManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
