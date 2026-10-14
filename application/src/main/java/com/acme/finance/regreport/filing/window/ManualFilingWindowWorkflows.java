package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualFilingWindowWorkflows {
    private ManualFilingWindowWorkflows() {}

    public static ManualFilingWindowCoordinator newManualFilingWindowCoordinator(ManualFilingWindowStore store, Clock clock) {
        return new ManualFilingWindowCoordinator(
                store,
                ManualFilingWindowRules.defaultManualFilingWindowValidator(),
                clock,
                new ArrayList<>(),
                ManualFilingWindowEngines.defaultManualFilingWindowEngine());
    }
}
