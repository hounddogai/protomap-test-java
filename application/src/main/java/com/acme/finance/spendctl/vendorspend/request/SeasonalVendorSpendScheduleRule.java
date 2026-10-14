package com.acme.finance.spendctl.vendorspend.request;

import java.util.List;

/** A rule a seasonal vendor spend schedule must pass. Check returns its problems, or none. */
public interface SeasonalVendorSpendScheduleRule {
    List<String> check(SeasonalVendorSpendSchedule item);
}
