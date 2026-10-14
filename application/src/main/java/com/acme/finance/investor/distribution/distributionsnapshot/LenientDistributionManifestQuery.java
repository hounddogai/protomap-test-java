package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient distribution manifests. Empty fields match all. */
public record LenientDistributionManifestQuery(String title, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(LenientDistributionManifest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientDistributionManifest> apply(List<LenientDistributionManifest> items) {
        List<LenientDistributionManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
