package com.acme.finance.spendctl.vendorspend.window;

import java.util.HashMap;

public final class BatchedVendorSpendSchedules {
    private BatchedVendorSpendSchedules() {}

    /** Starts a batched vendor spend schedule in status planned. */
    public static BatchedVendorSpendSchedule newBatchedVendorSpendSchedule(String code, String name) {
        return new BatchedVendorSpendSchedule(
                code,
                name,
                0,
                0.0,
                0.0,
                0.0,
                new HashMap<>(),
                0,
                0,
                "",
                0.0,
                BatchedVendorSpendScheduleStatus.PLANNED);
    }
}
