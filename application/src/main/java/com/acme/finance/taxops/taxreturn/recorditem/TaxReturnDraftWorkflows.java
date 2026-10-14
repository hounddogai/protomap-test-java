package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnDraftWorkflows {
    private TaxReturnDraftWorkflows() {}

    public static TaxReturnDraftManager newTaxReturnDraftManager(TaxReturnDraftStore store, Clock clock) {
        return new TaxReturnDraftManager(
                store,
                TaxReturnDraftRules.defaultTaxReturnDraftValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnDraftEngines.defaultTaxReturnDraftEngine());
    }
}
