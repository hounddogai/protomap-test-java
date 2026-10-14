package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects filing windows. Empty fields match all. */
public record FilingWindowQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(FilingWindow item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FilingWindow> apply(List<FilingWindow> items) {
        List<FilingWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
