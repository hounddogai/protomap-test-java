package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close manifests. Empty fields match all. */
public record PeriodCloseManifestQuery(String title, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseManifest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodCloseManifest> apply(List<PeriodCloseManifest> items) {
        List<PeriodCloseManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
