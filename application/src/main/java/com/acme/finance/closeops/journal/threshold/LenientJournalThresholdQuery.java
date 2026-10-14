package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient journal thresholds. Empty fields match all. */
public record LenientJournalThresholdQuery(String channel, double minWeight, List<String> statuses, int limit) {
    public boolean matches(LenientJournalThreshold item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientJournalThreshold> apply(List<LenientJournalThreshold> items) {
        List<LenientJournalThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
