package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalScheduleNoticeWorkflows {
    private GlobalScheduleNoticeWorkflows() {}

    public static GlobalScheduleNoticeWorkflow newGlobalScheduleNoticeWorkflow(GlobalScheduleNoticeStore store, Clock clock) {
        return new GlobalScheduleNoticeWorkflow(
                store,
                GlobalScheduleNoticeRules.defaultGlobalScheduleNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
