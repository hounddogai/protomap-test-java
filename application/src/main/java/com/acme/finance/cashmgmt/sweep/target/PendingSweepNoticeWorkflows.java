package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingSweepNoticeWorkflows {
    private PendingSweepNoticeWorkflows() {}

    public static PendingSweepNoticeManager newPendingSweepNoticeManager(PendingSweepNoticeStore store, Clock clock, Registry flags) {
        return new PendingSweepNoticeManager(
                store,
                PendingSweepNoticeRules.defaultPendingSweepNoticeValidator(),
                clock,
                new ArrayList<>(),
                PendingSweepNoticeEngines.defaultPendingSweepNoticeEngine(flags));
    }
}
