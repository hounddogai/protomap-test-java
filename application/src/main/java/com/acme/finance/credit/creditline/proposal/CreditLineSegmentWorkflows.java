package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineSegmentWorkflows {
    private CreditLineSegmentWorkflows() {}

    public static CreditLineSegmentManager newCreditLineSegmentManager(CreditLineSegmentStore store, Clock clock) {
        return new CreditLineSegmentManager(
                store,
                CreditLineSegmentRules.defaultCreditLineSegmentValidator(),
                clock,
                new ArrayList<>(),
                CreditLineSegmentEngines.defaultCreditLineSegmentEngine());
    }
}
