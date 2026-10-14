package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price bundles. Empty fields match all. */
public record StandalonePriceBundleQuery(String region, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceBundle item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StandalonePriceBundle> apply(List<StandalonePriceBundle> items) {
        List<StandalonePriceBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
