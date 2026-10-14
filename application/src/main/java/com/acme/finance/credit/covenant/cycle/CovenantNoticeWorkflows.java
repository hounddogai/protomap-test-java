package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantNoticeWorkflows {
    private CovenantNoticeWorkflows() {}

    public static CovenantNoticeDesk newCovenantNoticeDesk(CovenantNoticeStore store, Clock clock) {
        return new CovenantNoticeDesk(
                store,
                CovenantNoticeRules.defaultCovenantNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
