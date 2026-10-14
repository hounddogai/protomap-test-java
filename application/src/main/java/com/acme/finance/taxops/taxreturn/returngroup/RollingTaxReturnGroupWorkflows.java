package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingTaxReturnGroupWorkflows {
    private RollingTaxReturnGroupWorkflows() {}

    public static RollingTaxReturnGroupDesk newRollingTaxReturnGroupDesk(RollingTaxReturnGroupStore store, Clock clock) {
        return new RollingTaxReturnGroupDesk(
                store,
                RollingTaxReturnGroupRules.defaultRollingTaxReturnGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
