package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineManifestWorkflows {
    private CreditLineManifestWorkflows() {}

    public static CreditLineManifestCoordinator newCreditLineManifestCoordinator(CreditLineManifestStore store, Clock clock) {
        return new CreditLineManifestCoordinator(
                store,
                CreditLineManifestRules.defaultCreditLineManifestValidator(),
                clock,
                new ArrayList<>(),
                CreditLineManifestEngines.defaultCreditLineManifestEngine());
    }
}
