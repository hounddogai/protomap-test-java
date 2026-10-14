package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional headcount plan manifests. Empty fields match all. */
public record RegionalHeadcountPlanManifestQuery(String title, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(RegionalHeadcountPlanManifest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<RegionalHeadcountPlanManifest> apply(List<RegionalHeadcountPlanManifest> items) {
        List<RegionalHeadcountPlanManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
