package com.acme.finance.spendctl.vendorspend.window;

import java.util.List;

/** A rule a batched vendor spend schedule must pass. Check returns its problems, or none. */
public interface BatchedVendorSpendScheduleRule {
    List<String> check(BatchedVendorSpendSchedule item);
}
