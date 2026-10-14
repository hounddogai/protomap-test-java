package com.acme.finance.credit.rating.draft;

import java.util.List;

/** A rule a lenient rating forecast must pass. Check returns its problems, or none. */
public interface LenientRatingForecastRule {
    List<String> check(LenientRatingForecast item);
}
