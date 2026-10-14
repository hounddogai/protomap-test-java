package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects journal metrics. Empty fields match all. */
public record JournalMetricQuery(String source, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(JournalMetric item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<JournalMetric> apply(List<JournalMetric> items) {
        List<JournalMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
