package com.acme.finance.closeops.journal.metric;

import java.util.List;

/** A rule a journal forecast must pass. Check returns its problems, or none. */
public interface JournalForecastRule {
    List<String> check(JournalForecast item);
}
