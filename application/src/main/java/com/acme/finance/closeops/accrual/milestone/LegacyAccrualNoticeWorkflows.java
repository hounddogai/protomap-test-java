package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyAccrualNoticeWorkflows {
    private LegacyAccrualNoticeWorkflows() {}

    public static LegacyAccrualNoticeCoordinator newLegacyAccrualNoticeCoordinator(LegacyAccrualNoticeStore store, Clock clock) {
        return new LegacyAccrualNoticeCoordinator(
                store,
                LegacyAccrualNoticeRules.defaultLegacyAccrualNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
