package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingGroupWorkflows {
    private FilingGroupWorkflows() {}

    public static FilingGroupWorkflow newFilingGroupWorkflow(FilingGroupStore store, Clock clock) {
        return new FilingGroupWorkflow(
                store,
                FilingGroupRules.defaultFilingGroupValidator(),
                clock,
                new ArrayList<>(),
                FilingGroupEngines.defaultFilingGroupEngine());
    }
}
