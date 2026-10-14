package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price targets. Empty fields match all. */
public record StandalonePriceTargetQuery(String region, int minLimit, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceTarget item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StandalonePriceTarget> apply(List<StandalonePriceTarget> items) {
        List<StandalonePriceTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
