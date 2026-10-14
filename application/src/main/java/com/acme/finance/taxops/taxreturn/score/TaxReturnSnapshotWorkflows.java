package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnSnapshotWorkflows {
    private TaxReturnSnapshotWorkflows() {}

    public static TaxReturnSnapshotService newTaxReturnSnapshotService(TaxReturnSnapshotStore store, Clock clock) {
        return new TaxReturnSnapshotService(
                store,
                TaxReturnSnapshotRules.defaultTaxReturnSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
