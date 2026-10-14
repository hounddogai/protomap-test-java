package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive journal quotas. Empty fields match all. */
public record AdaptiveJournalQuotaQuery(String label, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveJournalQuota item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveJournalQuota> apply(List<AdaptiveJournalQuota> items) {
        List<AdaptiveJournalQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
