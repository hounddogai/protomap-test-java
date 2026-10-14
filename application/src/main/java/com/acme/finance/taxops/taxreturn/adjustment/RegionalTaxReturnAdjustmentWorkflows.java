package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalTaxReturnAdjustmentWorkflows {
    private RegionalTaxReturnAdjustmentWorkflows() {}

    public static RegionalTaxReturnAdjustmentManager newRegionalTaxReturnAdjustmentManager(RegionalTaxReturnAdjustmentStore store, Clock clock, Registry flags) {
        return new RegionalTaxReturnAdjustmentManager(
                store,
                RegionalTaxReturnAdjustmentRules.defaultRegionalTaxReturnAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                RegionalTaxReturnAdjustmentEngines.defaultRegionalTaxReturnAdjustmentEngine(flags));
    }
}
