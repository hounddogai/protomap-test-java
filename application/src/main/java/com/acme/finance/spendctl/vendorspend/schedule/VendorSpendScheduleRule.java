package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.List;

/** A rule a vendor spend schedule must pass. Check returns its problems, or none. */
public interface VendorSpendScheduleRule {
    List<String> check(VendorSpendSchedule item);
}
