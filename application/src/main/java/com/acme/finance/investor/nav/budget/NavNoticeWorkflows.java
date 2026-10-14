package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class NavNoticeWorkflows {
    private NavNoticeWorkflows() {}

    public static NavNoticeWorkflow newNavNoticeWorkflow(NavNoticeStore store, Clock clock, Registry flags) {
        return new NavNoticeWorkflow(
                store,
                NavNoticeRules.defaultNavNoticeValidator(),
                clock,
                new ArrayList<>(),
                NavNoticeEngines.defaultNavNoticeEngine(flags));
    }
}
