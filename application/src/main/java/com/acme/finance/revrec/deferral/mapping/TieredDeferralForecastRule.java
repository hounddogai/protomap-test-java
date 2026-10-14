package com.acme.finance.revrec.deferral.mapping;

import java.util.List;

/** A rule a tiered deferral forecast must pass. Check returns its problems, or none. */
public interface TieredDeferralForecastRule {
    List<String> check(TieredDeferralForecast item);
}
