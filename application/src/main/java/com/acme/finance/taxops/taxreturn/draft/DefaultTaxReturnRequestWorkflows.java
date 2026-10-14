package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultTaxReturnRequestWorkflows {
    private DefaultTaxReturnRequestWorkflows() {}

    public static DefaultTaxReturnRequestManager newDefaultTaxReturnRequestManager(DefaultTaxReturnRequestStore store, Clock clock) {
        return new DefaultTaxReturnRequestManager(
                store,
                DefaultTaxReturnRequestRules.defaultDefaultTaxReturnRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
