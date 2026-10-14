package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyAllocationRecordWorkflows {
    private LegacyAllocationRecordWorkflows() {}

    public static LegacyAllocationRecordDesk newLegacyAllocationRecordDesk(LegacyAllocationRecordStore store, Clock clock) {
        return new LegacyAllocationRecordDesk(
                store,
                LegacyAllocationRecordRules.defaultLegacyAllocationRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
