package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional journal forecasts. Empty fields match all. */
public record RegionalJournalForecastQuery(String source, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(RegionalJournalForecast item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalJournalForecast> apply(List<RegionalJournalForecast> items) {
        List<RegionalJournalForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
