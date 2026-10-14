package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive standalone price quotas. Empty fields match all. */
public record AdaptiveStandalonePriceQuotaQuery(String source, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(AdaptiveStandalonePriceQuota item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveStandalonePriceQuota> apply(List<AdaptiveStandalonePriceQuota> items) {
        List<AdaptiveStandalonePriceQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
