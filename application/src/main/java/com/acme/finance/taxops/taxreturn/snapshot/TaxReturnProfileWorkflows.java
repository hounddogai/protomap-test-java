package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnProfileWorkflows {
    private TaxReturnProfileWorkflows() {}

    public static TaxReturnProfileService newTaxReturnProfileService(TaxReturnProfileStore store, Clock clock) {
        return new TaxReturnProfileService(
                store,
                TaxReturnProfileRules.defaultTaxReturnProfileValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnProfileEngines.defaultTaxReturnProfileEngine());
    }
}
