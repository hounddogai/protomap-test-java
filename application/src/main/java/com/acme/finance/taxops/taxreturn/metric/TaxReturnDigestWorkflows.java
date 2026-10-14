package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxReturnDigestWorkflows {
    private TaxReturnDigestWorkflows() {}

    public static TaxReturnDigestCoordinator newTaxReturnDigestCoordinator(TaxReturnDigestStore store, Clock clock, Registry flags) {
        return new TaxReturnDigestCoordinator(
                store,
                TaxReturnDigestRules.defaultTaxReturnDigestValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnDigestEngines.defaultTaxReturnDigestEngine(flags));
    }
}
