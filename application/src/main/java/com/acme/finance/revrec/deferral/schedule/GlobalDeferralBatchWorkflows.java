package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalDeferralBatchWorkflows {
    private GlobalDeferralBatchWorkflows() {}

    public static GlobalDeferralBatchManager newGlobalDeferralBatchManager(GlobalDeferralBatchStore store, Clock clock, Registry flags) {
        return new GlobalDeferralBatchManager(
                store,
                GlobalDeferralBatchRules.defaultGlobalDeferralBatchValidator(),
                clock,
                new ArrayList<>(),
                GlobalDeferralBatchEngines.defaultGlobalDeferralBatchEngine(flags));
    }
}
