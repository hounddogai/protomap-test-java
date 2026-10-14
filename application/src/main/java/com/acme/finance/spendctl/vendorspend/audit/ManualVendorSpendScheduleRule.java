package com.acme.finance.spendctl.vendorspend.audit;

import java.util.List;

/** A rule a manual vendor spend schedule must pass. Check returns its problems, or none. */
public interface ManualVendorSpendScheduleRule {
    List<String> check(ManualVendorSpendSchedule item);
}
