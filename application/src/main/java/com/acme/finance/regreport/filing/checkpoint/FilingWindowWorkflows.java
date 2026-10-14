package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingWindowWorkflows {
    private FilingWindowWorkflows() {}

    public static FilingWindowDesk newFilingWindowDesk(FilingWindowStore store, Clock clock) {
        return new FilingWindowDesk(store, FilingWindowRules.defaultFilingWindowValidator(), clock, new ArrayList<>());
    }
}
