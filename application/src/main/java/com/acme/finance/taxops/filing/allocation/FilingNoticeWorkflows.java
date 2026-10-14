package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingNoticeWorkflows {
    private FilingNoticeWorkflows() {}

    public static FilingNoticeCoordinator newFilingNoticeCoordinator(FilingNoticeStore store, Clock clock) {
        return new FilingNoticeCoordinator(
                store,
                FilingNoticeRules.defaultFilingNoticeValidator(),
                clock,
                new ArrayList<>(),
                FilingNoticeEngines.defaultFilingNoticeEngine());
    }
}
