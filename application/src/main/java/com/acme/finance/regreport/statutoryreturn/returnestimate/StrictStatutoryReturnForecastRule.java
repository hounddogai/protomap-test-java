package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.List;

/** A rule a strict statutory return forecast must pass. Check returns its problems, or none. */
public interface StrictStatutoryReturnForecastRule {
    List<String> check(StrictStatutoryReturnForecast item);
}
