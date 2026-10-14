package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingRecordWorkflows {
    private FilingRecordWorkflows() {}

    public static FilingRecordCoordinator newFilingRecordCoordinator(FilingRecordStore store, Clock clock, Registry flags) {
        return new FilingRecordCoordinator(
                store,
                FilingRecordRules.defaultFilingRecordValidator(),
                clock,
                new ArrayList<>(),
                FilingRecordEngines.defaultFilingRecordEngine(flags));
    }
}
