package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxReturnWindowWorkflows {
    private TaxReturnWindowWorkflows() {}

    public static TaxReturnWindowManager newTaxReturnWindowManager(TaxReturnWindowStore store, Clock clock, Registry flags) {
        return new TaxReturnWindowManager(
                store,
                TaxReturnWindowRules.defaultTaxReturnWindowValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnWindowEngines.defaultTaxReturnWindowEngine(flags));
    }
}
