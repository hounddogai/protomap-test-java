package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;

/** A rule a batched provision forecast must pass. Check returns its problems, or none. */
public interface BatchedProvisionForecastRule {
    List<String> check(BatchedProvisionForecast item);
}
