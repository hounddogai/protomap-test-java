package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingRequestWorkflows {
    private WithholdingRequestWorkflows() {}

    public static WithholdingRequestService newWithholdingRequestService(WithholdingRequestStore store, Clock clock) {
        return new WithholdingRequestService(
                store,
                WithholdingRequestRules.defaultWithholdingRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
