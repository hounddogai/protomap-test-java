package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualNavRecordWorkflows {
    private ManualNavRecordWorkflows() {}

    public static ManualNavRecordService newManualNavRecordService(ManualNavRecordStore store, Clock clock) {
        return new ManualNavRecordService(
                store,
                ManualNavRecordRules.defaultManualNavRecordValidator(),
                clock,
                new ArrayList<>(),
                ManualNavRecordEngines.defaultManualNavRecordEngine());
    }
}
