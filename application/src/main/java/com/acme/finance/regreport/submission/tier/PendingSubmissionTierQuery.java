package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending submission tiers. Empty fields match all. */
public record PendingSubmissionTierQuery(String locale, int minSequence, List<String> statuses, int limit) {
    public boolean matches(PendingSubmissionTier item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingSubmissionTier> apply(List<PendingSubmissionTier> items) {
        List<PendingSubmissionTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
