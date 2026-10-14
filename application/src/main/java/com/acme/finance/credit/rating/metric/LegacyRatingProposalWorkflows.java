package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyRatingProposalWorkflows {
    private LegacyRatingProposalWorkflows() {}

    public static LegacyRatingProposalDesk newLegacyRatingProposalDesk(LegacyRatingProposalStore store, Clock clock) {
        return new LegacyRatingProposalDesk(
                store,
                LegacyRatingProposalRules.defaultLegacyRatingProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
