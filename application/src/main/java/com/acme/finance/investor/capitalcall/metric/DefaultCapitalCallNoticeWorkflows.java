package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultCapitalCallNoticeWorkflows {
    private DefaultCapitalCallNoticeWorkflows() {}

    public static DefaultCapitalCallNoticeManager newDefaultCapitalCallNoticeManager(DefaultCapitalCallNoticeStore store, Clock clock) {
        return new DefaultCapitalCallNoticeManager(
                store,
                DefaultCapitalCallNoticeRules.defaultDefaultCapitalCallNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
