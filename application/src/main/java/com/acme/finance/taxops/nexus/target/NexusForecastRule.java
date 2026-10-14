package com.acme.finance.taxops.nexus.target;

import java.util.List;

/** A rule a nexus forecast must pass. Check returns its problems, or none. */
public interface NexusForecastRule {
    List<String> check(NexusForecast item);
}
