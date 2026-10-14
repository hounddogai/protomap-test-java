package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledCollateralNoticeWorkflows {
    private ScheduledCollateralNoticeWorkflows() {}

    public static ScheduledCollateralNoticeCoordinator newScheduledCollateralNoticeCoordinator(ScheduledCollateralNoticeStore store, Clock clock, Registry flags) {
        return new ScheduledCollateralNoticeCoordinator(
                store,
                ScheduledCollateralNoticeRules.defaultScheduledCollateralNoticeValidator(),
                clock,
                new ArrayList<>(),
                ScheduledCollateralNoticeEngines.defaultScheduledCollateralNoticeEngine(flags));
    }
}
