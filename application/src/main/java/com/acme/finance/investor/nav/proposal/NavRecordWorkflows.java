package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NavRecordWorkflows {
    private NavRecordWorkflows() {}

    public static NavRecordService newNavRecordService(NavRecordStore store, Clock clock) {
        return new NavRecordService(
                store,
                NavRecordRules.defaultNavRecordValidator(),
                clock,
                new ArrayList<>(),
                NavRecordEngines.defaultNavRecordEngine());
    }
}
