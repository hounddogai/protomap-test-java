package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingProfileWorkflows {
    private FilingProfileWorkflows() {}

    public static FilingProfileWorkflow newFilingProfileWorkflow(FilingProfileStore store, Clock clock, Registry flags) {
        return new FilingProfileWorkflow(
                store,
                FilingProfileRules.defaultFilingProfileValidator(),
                clock,
                new ArrayList<>(),
                FilingProfileEngines.defaultFilingProfileEngine(flags));
    }
}
