package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling journal thresholds. Empty fields match all. */
public record RollingJournalThresholdQuery(String source, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(RollingJournalThreshold item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingJournalThreshold> apply(List<RollingJournalThreshold> items) {
        List<RollingJournalThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
