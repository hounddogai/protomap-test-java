package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingExceptionWorkflows {
    private WithholdingExceptionWorkflows() {}

    public static WithholdingExceptionManager newWithholdingExceptionManager(WithholdingExceptionStore store, Clock clock) {
        return new WithholdingExceptionManager(
                store,
                WithholdingExceptionRules.defaultWithholdingExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
