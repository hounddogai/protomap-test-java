package com.acme.finance.credit.rating.request;

import java.util.List;

/** A rule a rating forecast must pass. Check returns its problems, or none. */
public interface RatingForecastRule {
    List<String> check(RatingForecast item);
}
