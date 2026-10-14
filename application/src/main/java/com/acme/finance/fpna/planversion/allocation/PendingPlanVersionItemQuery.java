package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending plan version items. Empty fields match all. */
public record PendingPlanVersionItemQuery(String title, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(PendingPlanVersionItem item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingPlanVersionItem> apply(List<PendingPlanVersionItem> items) {
        List<PendingPlanVersionItem> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
