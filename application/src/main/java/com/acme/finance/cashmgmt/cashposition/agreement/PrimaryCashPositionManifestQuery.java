package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary cash position manifests. Empty fields match all. */
public record PrimaryCashPositionManifestQuery(String name, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(PrimaryCashPositionManifest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<PrimaryCashPositionManifest> apply(List<PrimaryCashPositionManifest> items) {
        List<PrimaryCashPositionManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
