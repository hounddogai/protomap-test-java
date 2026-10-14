package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ConsolidationReviewWorkflows {
    private ConsolidationReviewWorkflows() {}

    public static ConsolidationReviewService newConsolidationReviewService(ConsolidationReviewStore store, Clock clock, Registry flags) {
        return new ConsolidationReviewService(
                store,
                ConsolidationReviewRules.defaultConsolidationReviewValidator(),
                clock,
                new ArrayList<>(),
                ConsolidationReviewEngines.defaultConsolidationReviewEngine(flags));
    }
}
