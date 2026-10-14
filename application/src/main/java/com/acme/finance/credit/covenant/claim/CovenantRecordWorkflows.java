package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantRecordWorkflows {
    private CovenantRecordWorkflows() {}

    public static CovenantRecordService newCovenantRecordService(CovenantRecordStore store, Clock clock) {
        return new CovenantRecordService(
                store,
                CovenantRecordRules.defaultCovenantRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
