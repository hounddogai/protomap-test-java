package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualWindowWorkflows {
    private AccrualWindowWorkflows() {}

    public static AccrualWindowManager newAccrualWindowManager(AccrualWindowStore store, Clock clock) {
        return new AccrualWindowManager(
                store,
                AccrualWindowRules.defaultAccrualWindowValidator(),
                clock,
                new ArrayList<>(),
                AccrualWindowEngines.defaultAccrualWindowEngine());
    }
}
