package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedVendorSpendScheduleWorkflows {
    private BatchedVendorSpendScheduleWorkflows() {}

    public static BatchedVendorSpendScheduleWorkflow newBatchedVendorSpendScheduleWorkflow(BatchedVendorSpendScheduleStore store, Clock clock, Registry flags) {
        return new BatchedVendorSpendScheduleWorkflow(
                store,
                BatchedVendorSpendScheduleRules.defaultBatchedVendorSpendScheduleValidator(),
                clock,
                new ArrayList<>(),
                BatchedVendorSpendScheduleEngines.defaultBatchedVendorSpendScheduleEngine(flags));
    }
}
