package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotAdjustmentWorkflows {
    private TaxLotAdjustmentWorkflows() {}

    public static TaxLotAdjustmentManager newTaxLotAdjustmentManager(TaxLotAdjustmentStore store, Clock clock) {
        return new TaxLotAdjustmentManager(
                store,
                TaxLotAdjustmentRules.defaultTaxLotAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
