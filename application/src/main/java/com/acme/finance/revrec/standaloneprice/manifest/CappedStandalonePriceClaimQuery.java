package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped standalone price claims. Empty fields match all. */
public record CappedStandalonePriceClaimQuery(String name, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(CappedStandalonePriceClaim item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<CappedStandalonePriceClaim> apply(List<CappedStandalonePriceClaim> items) {
        List<CappedStandalonePriceClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
