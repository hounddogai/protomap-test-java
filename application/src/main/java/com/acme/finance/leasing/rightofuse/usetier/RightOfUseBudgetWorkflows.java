package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseBudgetWorkflows {
    private RightOfUseBudgetWorkflows() {}

    public static RightOfUseBudgetDesk newRightOfUseBudgetDesk(RightOfUseBudgetStore store, Clock clock) {
        return new RightOfUseBudgetDesk(
                store,
                RightOfUseBudgetRules.defaultRightOfUseBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
