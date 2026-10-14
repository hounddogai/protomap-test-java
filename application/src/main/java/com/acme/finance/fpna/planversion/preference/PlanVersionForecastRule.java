package com.acme.finance.fpna.planversion.preference;

import java.util.List;

/** A rule a plan version forecast must pass. Check returns its problems, or none. */
public interface PlanVersionForecastRule {
    List<String> check(PlanVersionForecast item);
}
