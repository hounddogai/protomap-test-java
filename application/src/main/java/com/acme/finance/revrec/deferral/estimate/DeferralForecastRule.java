package com.acme.finance.revrec.deferral.estimate;

import java.util.List;

/** A rule a deferral forecast must pass. Check returns its problems, or none. */
public interface DeferralForecastRule {
    List<String> check(DeferralForecast item);
}
