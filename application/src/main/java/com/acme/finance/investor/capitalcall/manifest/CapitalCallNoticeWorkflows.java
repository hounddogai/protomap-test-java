package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CapitalCallNoticeWorkflows {
    private CapitalCallNoticeWorkflows() {}

    public static CapitalCallNoticeDesk newCapitalCallNoticeDesk(CapitalCallNoticeStore store, Clock clock) {
        return new CapitalCallNoticeDesk(
                store,
                CapitalCallNoticeRules.defaultCapitalCallNoticeValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallNoticeEngines.defaultCapitalCallNoticeEngine());
    }
}
