package com.acme.finance.investor.allocation.allocationitem;

import java.util.List;

/** A rule a pending allocation forecast must pass. Check returns its problems, or none. */
public interface PendingAllocationForecastRule {
    List<String> check(PendingAllocationForecast item);
}
