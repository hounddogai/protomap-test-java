package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CollateralNoticeWorkflows {
    private CollateralNoticeWorkflows() {}

    public static CollateralNoticeDesk newCollateralNoticeDesk(CollateralNoticeStore store, Clock clock) {
        return new CollateralNoticeDesk(
                store,
                CollateralNoticeRules.defaultCollateralNoticeValidator(),
                clock,
                new ArrayList<>(),
                CollateralNoticeEngines.defaultCollateralNoticeEngine());
    }
}
