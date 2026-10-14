package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingBundleWorkflows {
    private FilingBundleWorkflows() {}

    public static FilingBundleService newFilingBundleService(FilingBundleStore store, Clock clock) {
        return new FilingBundleService(
                store,
                FilingBundleRules.defaultFilingBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
