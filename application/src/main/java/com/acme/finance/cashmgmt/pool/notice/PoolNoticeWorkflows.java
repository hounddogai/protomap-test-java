package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PoolNoticeWorkflows {
    private PoolNoticeWorkflows() {}

    public static PoolNoticeCoordinator newPoolNoticeCoordinator(PoolNoticeStore store, Clock clock, Registry flags) {
        return new PoolNoticeCoordinator(
                store,
                PoolNoticeRules.defaultPoolNoticeValidator(),
                clock,
                new ArrayList<>(),
                PoolNoticeEngines.defaultPoolNoticeEngine(flags));
    }
}
