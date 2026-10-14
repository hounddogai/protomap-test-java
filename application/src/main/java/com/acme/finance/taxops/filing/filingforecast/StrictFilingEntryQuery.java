package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict filing entries. Empty fields match all. */
public record StrictFilingEntryQuery(String title, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(StrictFilingEntry item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictFilingEntry> apply(List<StrictFilingEntry> items) {
        List<StrictFilingEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
