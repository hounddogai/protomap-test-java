package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralSlotWorkflows {
    private DeferralSlotWorkflows() {}

    public static DeferralSlotManager newDeferralSlotManager(DeferralSlotStore store, Clock clock) {
        return new DeferralSlotManager(
                store,
                DeferralSlotRules.defaultDeferralSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
