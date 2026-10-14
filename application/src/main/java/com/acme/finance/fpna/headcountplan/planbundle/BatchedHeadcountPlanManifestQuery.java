package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched headcount plan manifests. Empty fields match all. */
public record BatchedHeadcountPlanManifestQuery(String label, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(BatchedHeadcountPlanManifest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedHeadcountPlanManifest> apply(List<BatchedHeadcountPlanManifest> items) {
        List<BatchedHeadcountPlanManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
