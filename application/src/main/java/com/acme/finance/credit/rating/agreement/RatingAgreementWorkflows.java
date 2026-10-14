package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingAgreementWorkflows {
    private RatingAgreementWorkflows() {}

    public static RatingAgreementDesk newRatingAgreementDesk(RatingAgreementStore store, Clock clock) {
        return new RatingAgreementDesk(
                store,
                RatingAgreementRules.defaultRatingAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
