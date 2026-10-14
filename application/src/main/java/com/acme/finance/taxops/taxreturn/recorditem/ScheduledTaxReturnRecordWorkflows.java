package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledTaxReturnRecordWorkflows {
    private ScheduledTaxReturnRecordWorkflows() {}

    public static ScheduledTaxReturnRecordManager newScheduledTaxReturnRecordManager(ScheduledTaxReturnRecordStore store, Clock clock) {
        return new ScheduledTaxReturnRecordManager(
                store,
                ScheduledTaxReturnRecordRules.defaultScheduledTaxReturnRecordValidator(),
                clock,
                new ArrayList<>(),
                ScheduledTaxReturnRecordEngines.defaultScheduledTaxReturnRecordEngine());
    }
}
