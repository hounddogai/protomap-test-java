package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualCreditLineGroupWorkflows {
    private ManualCreditLineGroupWorkflows() {}

    public static ManualCreditLineGroupCoordinator newManualCreditLineGroupCoordinator(ManualCreditLineGroupStore store, Clock clock) {
        return new ManualCreditLineGroupCoordinator(
                store,
                ManualCreditLineGroupRules.defaultManualCreditLineGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
