package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted provision summaries. Empty fields match all. */
public record WeightedProvisionSummaryQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(WeightedProvisionSummary item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<WeightedProvisionSummary> apply(List<WeightedProvisionSummary> items) {
        List<WeightedProvisionSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
