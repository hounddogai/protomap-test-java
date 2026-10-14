package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralRecordWorkflows {
    private DeferralRecordWorkflows() {}

    public static DeferralRecordCoordinator newDeferralRecordCoordinator(DeferralRecordStore store, Clock clock) {
        return new DeferralRecordCoordinator(
                store,
                DeferralRecordRules.defaultDeferralRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
