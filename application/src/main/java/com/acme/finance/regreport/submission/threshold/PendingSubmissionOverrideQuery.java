package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending submission overrides. Empty fields match all. */
public record PendingSubmissionOverrideQuery(String title, double minCost, List<String> statuses, int limit) {
    public boolean matches(PendingSubmissionOverride item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingSubmissionOverride> apply(List<PendingSubmissionOverride> items) {
        List<PendingSubmissionOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
