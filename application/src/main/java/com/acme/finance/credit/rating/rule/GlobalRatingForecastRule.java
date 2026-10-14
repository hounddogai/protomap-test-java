package com.acme.finance.credit.rating.rule;

import java.util.List;

/** A rule a global rating forecast must pass. Check returns its problems, or none. */
public interface GlobalRatingForecastRule {
    List<String> check(GlobalRatingForecast item);
}
