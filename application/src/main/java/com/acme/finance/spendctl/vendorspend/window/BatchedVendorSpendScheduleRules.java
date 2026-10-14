package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public final class BatchedVendorSpendScheduleRules {
    private BatchedVendorSpendScheduleRules() {}

    public static BatchedVendorSpendScheduleValidator defaultBatchedVendorSpendScheduleValidator() {
        return new BatchedVendorSpendScheduleValidator(
                new ArrayList<>(List.of(
                        new BatchedVendorSpendScheduleExposureRangeRule(2.1, 1542.7),
                        new BatchedVendorSpendScheduleRequiredNameRule("batched vendor spend schedule needs an entry"),
                        new BatchedVendorSpendScheduleRequiredCodeRule("batched vendor spend schedule needs this field"))));
    }
}
