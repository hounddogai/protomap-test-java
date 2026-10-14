package com.acme.finance.taxops.provision.preference;

import java.util.List;

/** A rule a provision forecast must pass. Check returns its problems, or none. */
public interface ProvisionForecastRule {
    List<String> check(ProvisionForecast item);
}
