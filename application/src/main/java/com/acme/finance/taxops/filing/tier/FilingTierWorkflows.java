package com.acme.finance.taxops.filing.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingTierWorkflows {
    private FilingTierWorkflows() {}

    public static FilingTierManager newFilingTierManager(FilingTierStore store, Clock clock) {
        return new FilingTierManager(
                store,
                FilingTierRules.defaultFilingTierValidator(),
                clock,
                new ArrayList<>(),
                FilingTierEngines.defaultFilingTierEngine());
    }
}
