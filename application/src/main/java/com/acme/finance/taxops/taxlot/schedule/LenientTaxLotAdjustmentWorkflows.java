package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientTaxLotAdjustmentWorkflows {
    private LenientTaxLotAdjustmentWorkflows() {}

    public static LenientTaxLotAdjustmentWorkflow newLenientTaxLotAdjustmentWorkflow(LenientTaxLotAdjustmentStore store, Clock clock, Registry flags) {
        return new LenientTaxLotAdjustmentWorkflow(
                store,
                LenientTaxLotAdjustmentRules.defaultLenientTaxLotAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                LenientTaxLotAdjustmentEngines.defaultLenientTaxLotAdjustmentEngine(flags));
    }
}
