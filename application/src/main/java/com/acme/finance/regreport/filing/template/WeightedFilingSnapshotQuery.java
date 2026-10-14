package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted filing snapshots. Empty fields match all. */
public record WeightedFilingSnapshotQuery(String locale, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(WeightedFilingSnapshot item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedFilingSnapshot> apply(List<WeightedFilingSnapshot> items) {
        List<WeightedFilingSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
