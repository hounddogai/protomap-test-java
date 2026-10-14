package com.acme.finance.revrec.deferral.schedule;

import java.util.List;

/** A rule a manual deferral forecast must pass. Check returns its problems, or none. */
public interface ManualDeferralForecastRule {
    List<String> check(ManualDeferralForecast item);
}
