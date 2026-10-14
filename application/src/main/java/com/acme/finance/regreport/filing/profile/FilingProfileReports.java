package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingProfileReports {
    private FilingProfileReports() {}

    public static FilingProfileReport buildFilingProfileReport(String title, List<FilingProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingProfileReport(title, totals, counts, clock.now());
    }
}
