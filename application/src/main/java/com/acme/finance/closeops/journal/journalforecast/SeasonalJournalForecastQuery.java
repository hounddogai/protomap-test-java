package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal journal forecasts. Empty fields match all. */
public record SeasonalJournalForecastQuery(String label, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(SeasonalJournalForecast item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalJournalForecast> apply(List<SeasonalJournalForecast> items) {
        List<SeasonalJournalForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
