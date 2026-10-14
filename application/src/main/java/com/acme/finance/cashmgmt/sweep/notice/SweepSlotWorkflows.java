package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepSlotWorkflows {
    private SweepSlotWorkflows() {}

    public static SweepSlotManager newSweepSlotManager(SweepSlotStore store, Clock clock) {
        return new SweepSlotManager(store, SweepSlotRules.defaultSweepSlotValidator(), clock, new ArrayList<>());
    }
}
