package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnAdjustmentWorkflows {
    private TaxReturnAdjustmentWorkflows() {}

    public static TaxReturnAdjustmentDesk newTaxReturnAdjustmentDesk(TaxReturnAdjustmentStore store, Clock clock) {
        return new TaxReturnAdjustmentDesk(
                store,
                TaxReturnAdjustmentRules.defaultTaxReturnAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
