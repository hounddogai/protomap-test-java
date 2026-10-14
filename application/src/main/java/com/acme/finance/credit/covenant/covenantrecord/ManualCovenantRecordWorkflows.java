package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualCovenantRecordWorkflows {
    private ManualCovenantRecordWorkflows() {}

    public static ManualCovenantRecordDesk newManualCovenantRecordDesk(ManualCovenantRecordStore store, Clock clock) {
        return new ManualCovenantRecordDesk(
                store,
                ManualCovenantRecordRules.defaultManualCovenantRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
