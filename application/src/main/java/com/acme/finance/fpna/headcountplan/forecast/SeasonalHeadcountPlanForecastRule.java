package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;

/** A rule a seasonal headcount plan forecast must pass. Check returns its problems, or none. */
public interface SeasonalHeadcountPlanForecastRule {
    List<String> check(SeasonalHeadcountPlanForecast item);
}
