package com.acme.finance.credit.covenant.cycle;

import java.util.List;

/** A rule a legacy covenant forecast must pass. Check returns its problems, or none. */
public interface LegacyCovenantForecastRule {
    List<String> check(LegacyCovenantForecast item);
}
