package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientNavNoticeWorkflows {
    private LenientNavNoticeWorkflows() {}

    public static LenientNavNoticeWorkflow newLenientNavNoticeWorkflow(LenientNavNoticeStore store, Clock clock) {
        return new LenientNavNoticeWorkflow(
                store,
                LenientNavNoticeRules.defaultLenientNavNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
