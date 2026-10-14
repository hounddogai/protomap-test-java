package com.acme.finance.closeops.journal.forecast;

import java.util.List;

/** A rule a rolling journal forecast must pass. Check returns its problems, or none. */
public interface RollingJournalForecastRule {
    List<String> check(RollingJournalForecast item);
}
