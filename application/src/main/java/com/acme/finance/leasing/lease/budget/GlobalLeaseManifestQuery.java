package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global lease manifests. Empty fields match all. */
public record GlobalLeaseManifestQuery(String title, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(GlobalLeaseManifest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalLeaseManifest> apply(List<GlobalLeaseManifest> items) {
        List<GlobalLeaseManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
