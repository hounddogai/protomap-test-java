package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnAssignmentWorkflows {
    private TaxReturnAssignmentWorkflows() {}

    public static TaxReturnAssignmentManager newTaxReturnAssignmentManager(TaxReturnAssignmentStore store, Clock clock) {
        return new TaxReturnAssignmentManager(
                store,
                TaxReturnAssignmentRules.defaultTaxReturnAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
