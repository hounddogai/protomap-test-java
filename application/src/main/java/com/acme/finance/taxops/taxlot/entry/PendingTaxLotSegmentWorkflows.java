package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingTaxLotSegmentWorkflows {
    private PendingTaxLotSegmentWorkflows() {}

    public static PendingTaxLotSegmentService newPendingTaxLotSegmentService(PendingTaxLotSegmentStore store, Clock clock) {
        return new PendingTaxLotSegmentService(
                store,
                PendingTaxLotSegmentRules.defaultPendingTaxLotSegmentValidator(),
                clock,
                new ArrayList<>(),
                PendingTaxLotSegmentEngines.defaultPendingTaxLotSegmentEngine());
    }
}
