package com.acme.finance.investor.allocation.estimate;

import java.util.List;

/** A rule a allocation forecast must pass. Check returns its problems, or none. */
public interface AllocationForecastRule {
    List<String> check(AllocationForecast item);
}
