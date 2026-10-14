package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingVarianceWorkflows {
    private FilingVarianceWorkflows() {}

    public static FilingVarianceService newFilingVarianceService(FilingVarianceStore store, Clock clock) {
        return new FilingVarianceService(
                store,
                FilingVarianceRules.defaultFilingVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
