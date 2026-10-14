package com.acme.finance.fpna.driver.plan;

import java.util.List;

/** A rule a tiered driver forecast must pass. Check returns its problems, or none. */
public interface TieredDriverForecastRule {
    List<String> check(TieredDriverForecast item);
}
