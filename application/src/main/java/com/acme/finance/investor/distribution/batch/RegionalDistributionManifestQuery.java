package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional distribution manifests. Empty fields match all. */
public record RegionalDistributionManifestQuery(String category, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(RegionalDistributionManifest item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<RegionalDistributionManifest> apply(List<RegionalDistributionManifest> items) {
        List<RegionalDistributionManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
