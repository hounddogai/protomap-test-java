package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualFilingTierWorkflows {
    private ManualFilingTierWorkflows() {}

    public static ManualFilingTierManager newManualFilingTierManager(ManualFilingTierStore store, Clock clock) {
        return new ManualFilingTierManager(
                store,
                ManualFilingTierRules.defaultManualFilingTierValidator(),
                clock,
                new ArrayList<>(),
                ManualFilingTierEngines.defaultManualFilingTierEngine());
    }
}
