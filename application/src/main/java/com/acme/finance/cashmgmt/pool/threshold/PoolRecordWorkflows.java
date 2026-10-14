package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PoolRecordWorkflows {
    private PoolRecordWorkflows() {}

    public static PoolRecordCoordinator newPoolRecordCoordinator(PoolRecordStore store, Clock clock) {
        return new PoolRecordCoordinator(store, PoolRecordRules.defaultPoolRecordValidator(), clock, new ArrayList<>());
    }
}
