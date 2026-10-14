package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingSegmentWorkflows {
    private FilingSegmentWorkflows() {}

    public static FilingSegmentCoordinator newFilingSegmentCoordinator(FilingSegmentStore store, Clock clock, Registry flags) {
        return new FilingSegmentCoordinator(
                store,
                FilingSegmentRules.defaultFilingSegmentValidator(),
                clock,
                new ArrayList<>(),
                FilingSegmentEngines.defaultFilingSegmentEngine(flags));
    }
}
