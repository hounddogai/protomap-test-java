package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional spend limit manifests. Empty fields match all. */
public record RegionalSpendLimitManifestQuery(String region, double minRate, List<String> statuses, int limit) {
    public boolean matches(RegionalSpendLimitManifest item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalSpendLimitManifest> apply(List<RegionalSpendLimitManifest> items) {
        List<RegionalSpendLimitManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
