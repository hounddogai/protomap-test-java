package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnManifestWorkflows {
    private TaxReturnManifestWorkflows() {}

    public static TaxReturnManifestManager newTaxReturnManifestManager(TaxReturnManifestStore store, Clock clock) {
        return new TaxReturnManifestManager(
                store,
                TaxReturnManifestRules.defaultTaxReturnManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
