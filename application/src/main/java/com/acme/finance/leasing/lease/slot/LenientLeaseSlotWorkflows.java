package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientLeaseSlotWorkflows {
    private LenientLeaseSlotWorkflows() {}

    public static LenientLeaseSlotDesk newLenientLeaseSlotDesk(LenientLeaseSlotStore store, Clock clock) {
        return new LenientLeaseSlotDesk(
                store,
                LenientLeaseSlotRules.defaultLenientLeaseSlotValidator(),
                clock,
                new ArrayList<>(),
                LenientLeaseSlotEngines.defaultLenientLeaseSlotEngine());
    }
}
