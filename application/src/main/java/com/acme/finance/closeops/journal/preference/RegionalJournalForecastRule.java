package com.acme.finance.closeops.journal.preference;

import java.util.List;

/** A rule a regional journal forecast must pass. Check returns its problems, or none. */
public interface RegionalJournalForecastRule {
    List<String> check(RegionalJournalForecast item);
}
