package com.acme.finance.fpna.planversion.proposal;

import java.util.List;

/** A rule a manual plan version forecast must pass. Check returns its problems, or none. */
public interface ManualPlanVersionForecastRule {
    List<String> check(ManualPlanVersionForecast item);
}
