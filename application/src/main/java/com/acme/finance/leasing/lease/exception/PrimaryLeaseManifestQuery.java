package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary lease manifests. Empty fields match all. */
public record PrimaryLeaseManifestQuery(String name, int minRetries, List<String> statuses, int limit) {
    public boolean matches(PrimaryLeaseManifest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<PrimaryLeaseManifest> apply(List<PrimaryLeaseManifest> items) {
        List<PrimaryLeaseManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
