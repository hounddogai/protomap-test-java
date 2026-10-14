package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryCreditLineWindowWorkflows {
    private PrimaryCreditLineWindowWorkflows() {}

    public static PrimaryCreditLineWindowDesk newPrimaryCreditLineWindowDesk(PrimaryCreditLineWindowStore store, Clock clock) {
        return new PrimaryCreditLineWindowDesk(
                store,
                PrimaryCreditLineWindowRules.defaultPrimaryCreditLineWindowValidator(),
                clock,
                new ArrayList<>(),
                PrimaryCreditLineWindowEngines.defaultPrimaryCreditLineWindowEngine());
    }
}
