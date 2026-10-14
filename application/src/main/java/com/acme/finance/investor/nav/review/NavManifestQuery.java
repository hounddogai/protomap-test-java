package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects nav manifests. Empty fields match all. */
public record NavManifestQuery(String category, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(NavManifest item) {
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

    public List<NavManifest> apply(List<NavManifest> items) {
        List<NavManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
