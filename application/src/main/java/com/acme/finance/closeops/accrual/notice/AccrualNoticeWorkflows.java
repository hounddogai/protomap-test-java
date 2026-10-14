package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualNoticeWorkflows {
    private AccrualNoticeWorkflows() {}

    public static AccrualNoticeWorkflow newAccrualNoticeWorkflow(AccrualNoticeStore store, Clock clock) {
        return new AccrualNoticeWorkflow(
                store,
                AccrualNoticeRules.defaultAccrualNoticeValidator(),
                clock,
                new ArrayList<>(),
                AccrualNoticeEngines.defaultAccrualNoticeEngine());
    }
}
