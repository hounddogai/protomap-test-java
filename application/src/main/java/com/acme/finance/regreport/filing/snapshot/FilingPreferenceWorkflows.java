package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingPreferenceWorkflows {
    private FilingPreferenceWorkflows() {}

    public static FilingPreferenceWorkflow newFilingPreferenceWorkflow(FilingPreferenceStore store, Clock clock, Registry flags) {
        return new FilingPreferenceWorkflow(
                store,
                FilingPreferenceRules.defaultFilingPreferenceValidator(),
                clock,
                new ArrayList<>(),
                FilingPreferenceEngines.defaultFilingPreferenceEngine(flags));
    }
}
