package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingPlanWorkflows {
    private FilingPlanWorkflows() {}

    public static FilingPlanDesk newFilingPlanDesk(FilingPlanStore store, Clock clock) {
        return new FilingPlanDesk(store, FilingPlanRules.defaultFilingPlanValidator(), clock, new ArrayList<>());
    }
}
