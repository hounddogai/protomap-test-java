package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingSegmentWorkflows {
    private FilingSegmentWorkflows() {}

    public static FilingSegmentCoordinator newFilingSegmentCoordinator(FilingSegmentStore store, Clock clock) {
        return new FilingSegmentCoordinator(
                store,
                FilingSegmentRules.defaultFilingSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
