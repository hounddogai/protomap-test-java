package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyTaxReturnReviewWorkflows {
    private LegacyTaxReturnReviewWorkflows() {}

    public static LegacyTaxReturnReviewCoordinator newLegacyTaxReturnReviewCoordinator(LegacyTaxReturnReviewStore store, Clock clock, Registry flags) {
        return new LegacyTaxReturnReviewCoordinator(
                store,
                LegacyTaxReturnReviewRules.defaultLegacyTaxReturnReviewValidator(),
                clock,
                new ArrayList<>(),
                LegacyTaxReturnReviewEngines.defaultLegacyTaxReturnReviewEngine(flags));
    }
}
