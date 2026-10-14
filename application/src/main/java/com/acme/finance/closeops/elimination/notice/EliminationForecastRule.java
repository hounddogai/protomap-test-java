package com.acme.finance.closeops.elimination.notice;

import java.util.List;

/** A rule a elimination forecast must pass. Check returns its problems, or none. */
public interface EliminationForecastRule {
    List<String> check(EliminationForecast item);
}
