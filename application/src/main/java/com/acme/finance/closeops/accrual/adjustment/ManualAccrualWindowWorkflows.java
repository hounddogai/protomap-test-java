package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualAccrualWindowWorkflows {
    private ManualAccrualWindowWorkflows() {}

    public static ManualAccrualWindowDesk newManualAccrualWindowDesk(ManualAccrualWindowStore store, Clock clock) {
        return new ManualAccrualWindowDesk(
                store,
                ManualAccrualWindowRules.defaultManualAccrualWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
