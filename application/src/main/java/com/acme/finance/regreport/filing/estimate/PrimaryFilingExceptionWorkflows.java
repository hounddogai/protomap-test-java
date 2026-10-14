package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryFilingExceptionWorkflows {
    private PrimaryFilingExceptionWorkflows() {}

    public static PrimaryFilingExceptionDesk newPrimaryFilingExceptionDesk(PrimaryFilingExceptionStore store, Clock clock, Registry flags) {
        return new PrimaryFilingExceptionDesk(
                store,
                PrimaryFilingExceptionRules.defaultPrimaryFilingExceptionValidator(),
                clock,
                new ArrayList<>(),
                PrimaryFilingExceptionEngines.defaultPrimaryFilingExceptionEngine(flags));
    }
}
