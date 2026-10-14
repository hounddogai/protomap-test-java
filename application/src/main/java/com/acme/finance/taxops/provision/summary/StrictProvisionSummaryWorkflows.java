package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictProvisionSummaryWorkflows {
    private StrictProvisionSummaryWorkflows() {}

    public static StrictProvisionSummaryDesk newStrictProvisionSummaryDesk(StrictProvisionSummaryStore store, Clock clock, Registry flags) {
        return new StrictProvisionSummaryDesk(
                store,
                StrictProvisionSummaryRules.defaultStrictProvisionSummaryValidator(),
                clock,
                new ArrayList<>(),
                StrictProvisionSummaryEngines.defaultStrictProvisionSummaryEngine(flags));
    }
}
