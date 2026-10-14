package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingExceptionWorkflows {
    private FilingExceptionWorkflows() {}

    public static FilingExceptionService newFilingExceptionService(FilingExceptionStore store, Clock clock) {
        return new FilingExceptionService(
                store,
                FilingExceptionRules.defaultFilingExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
