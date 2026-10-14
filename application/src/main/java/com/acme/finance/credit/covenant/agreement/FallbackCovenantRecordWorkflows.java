package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackCovenantRecordWorkflows {
    private FallbackCovenantRecordWorkflows() {}

    public static FallbackCovenantRecordManager newFallbackCovenantRecordManager(FallbackCovenantRecordStore store, Clock clock) {
        return new FallbackCovenantRecordManager(
                store,
                FallbackCovenantRecordRules.defaultFallbackCovenantRecordValidator(),
                clock,
                new ArrayList<>(),
                FallbackCovenantRecordEngines.defaultFallbackCovenantRecordEngine());
    }
}
