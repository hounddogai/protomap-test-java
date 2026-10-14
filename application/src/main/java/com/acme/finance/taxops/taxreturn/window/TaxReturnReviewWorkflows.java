package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnReviewWorkflows {
    private TaxReturnReviewWorkflows() {}

    public static TaxReturnReviewDesk newTaxReturnReviewDesk(TaxReturnReviewStore store, Clock clock) {
        return new TaxReturnReviewDesk(
                store,
                TaxReturnReviewRules.defaultTaxReturnReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
