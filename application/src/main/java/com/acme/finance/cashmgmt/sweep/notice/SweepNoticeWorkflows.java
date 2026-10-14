package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepNoticeWorkflows {
    private SweepNoticeWorkflows() {}

    public static SweepNoticeService newSweepNoticeService(SweepNoticeStore store, Clock clock) {
        return new SweepNoticeService(
                store,
                SweepNoticeRules.defaultSweepNoticeValidator(),
                clock,
                new ArrayList<>(),
                SweepNoticeEngines.defaultSweepNoticeEngine());
    }
}
