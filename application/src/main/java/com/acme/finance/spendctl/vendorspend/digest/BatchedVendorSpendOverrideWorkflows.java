package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedVendorSpendOverrideWorkflows {
    private BatchedVendorSpendOverrideWorkflows() {}

    public static BatchedVendorSpendOverrideDesk newBatchedVendorSpendOverrideDesk(BatchedVendorSpendOverrideStore store, Clock clock) {
        return new BatchedVendorSpendOverrideDesk(
                store,
                BatchedVendorSpendOverrideRules.defaultBatchedVendorSpendOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
