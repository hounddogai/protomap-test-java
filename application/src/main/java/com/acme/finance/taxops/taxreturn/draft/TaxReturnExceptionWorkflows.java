package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnExceptionWorkflows {
    private TaxReturnExceptionWorkflows() {}

    public static TaxReturnExceptionService newTaxReturnExceptionService(TaxReturnExceptionStore store, Clock clock) {
        return new TaxReturnExceptionService(
                store,
                TaxReturnExceptionRules.defaultTaxReturnExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
