package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects journal thresholds. Empty fields match all. */
public record JournalThresholdQuery(String unit, double minRate, List<String> statuses, int limit) {
    public boolean matches(JournalThreshold item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<JournalThreshold> apply(List<JournalThreshold> items) {
        List<JournalThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
