package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered accrual manifests. Empty fields match all. */
public record TieredAccrualManifestQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(TieredAccrualManifest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<TieredAccrualManifest> apply(List<TieredAccrualManifest> items) {
        List<TieredAccrualManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
