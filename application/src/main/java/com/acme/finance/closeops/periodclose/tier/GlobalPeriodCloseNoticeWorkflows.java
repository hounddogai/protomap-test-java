package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalPeriodCloseNoticeWorkflows {
    private GlobalPeriodCloseNoticeWorkflows() {}

    public static GlobalPeriodCloseNoticeService newGlobalPeriodCloseNoticeService(GlobalPeriodCloseNoticeStore store, Clock clock, Registry flags) {
        return new GlobalPeriodCloseNoticeService(
                store,
                GlobalPeriodCloseNoticeRules.defaultGlobalPeriodCloseNoticeValidator(),
                clock,
                new ArrayList<>(),
                GlobalPeriodCloseNoticeEngines.defaultGlobalPeriodCloseNoticeEngine(flags));
    }
}
