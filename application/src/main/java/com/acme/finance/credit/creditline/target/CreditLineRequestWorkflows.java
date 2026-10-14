package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineRequestWorkflows {
    private CreditLineRequestWorkflows() {}

    public static CreditLineRequestService newCreditLineRequestService(CreditLineRequestStore store, Clock clock) {
        return new CreditLineRequestService(
                store,
                CreditLineRequestRules.defaultCreditLineRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
