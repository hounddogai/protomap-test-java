package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxReturnScoreWorkflows {
    private TaxReturnScoreWorkflows() {}

    public static TaxReturnScoreService newTaxReturnScoreService(TaxReturnScoreStore store, Clock clock, Registry flags) {
        return new TaxReturnScoreService(
                store,
                TaxReturnScoreRules.defaultTaxReturnScoreValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnScoreEngines.defaultTaxReturnScoreEngine(flags));
    }
}
