package com.acme.finance.leasing.renewal.entry;

import java.util.List;

/** A rule a renewal forecast must pass. Check returns its problems, or none. */
public interface RenewalForecastRule {
    List<String> check(RenewalForecast item);
}
