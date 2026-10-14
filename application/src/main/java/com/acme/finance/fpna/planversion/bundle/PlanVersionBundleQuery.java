package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects plan version bundles. Empty fields match all. */
public record PlanVersionBundleQuery(String label, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(PlanVersionBundle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PlanVersionBundle> apply(List<PlanVersionBundle> items) {
        List<PlanVersionBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
