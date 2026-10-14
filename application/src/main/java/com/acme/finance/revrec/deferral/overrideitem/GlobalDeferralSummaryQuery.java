package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global deferral summaries. Empty fields match all. */
public record GlobalDeferralSummaryQuery(String category, int minRetries, List<String> statuses, int limit) {
    public boolean matches(GlobalDeferralSummary item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalDeferralSummary> apply(List<GlobalDeferralSummary> items) {
        List<GlobalDeferralSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
