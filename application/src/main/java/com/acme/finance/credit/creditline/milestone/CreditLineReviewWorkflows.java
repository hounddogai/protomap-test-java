package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CreditLineReviewWorkflows {
    private CreditLineReviewWorkflows() {}

    public static CreditLineReviewDesk newCreditLineReviewDesk(CreditLineReviewStore store, Clock clock, Registry flags) {
        return new CreditLineReviewDesk(
                store,
                CreditLineReviewRules.defaultCreditLineReviewValidator(),
                clock,
                new ArrayList<>(),
                CreditLineReviewEngines.defaultCreditLineReviewEngine(flags));
    }
}
