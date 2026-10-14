package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralNoticeWorkflows {
    private DeferralNoticeWorkflows() {}

    public static DeferralNoticeWorkflow newDeferralNoticeWorkflow(DeferralNoticeStore store, Clock clock) {
        return new DeferralNoticeWorkflow(
                store,
                DeferralNoticeRules.defaultDeferralNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
