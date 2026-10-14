package com.acme.finance.fpna.headcountplan.planledger;

import java.util.List;

/** A rule a headcount plan forecast must pass. Check returns its problems, or none. */
public interface HeadcountPlanForecastRule {
    List<String> check(HeadcountPlanForecast item);
}
